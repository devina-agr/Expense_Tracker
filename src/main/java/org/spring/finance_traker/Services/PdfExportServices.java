package org.spring.finance_traker.Services;

import com.lowagie.text.FontFactory;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfTable;
import com.lowagie.text.pdf.PdfWriter;
import org.spring.finance_traker.Model.Category;
import org.spring.finance_traker.Model.Expense;
import org.spring.finance_traker.Model.User;
import org.springframework.stereotype.Service;
import com.lowagie.text.Document;
import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class PdfExportServices {


    private final CategoryServices categoryServices;

    public PdfExportServices(CategoryServices categoryServices) {
        this.categoryServices = categoryServices;
    }

    public byte[] generatePdf(List<Expense> expensesList, User user) {
        try{

            ByteArrayOutputStream byteArrayOutputStream= new ByteArrayOutputStream();
            Document document = new Document();

            //PdfWriter is responsible for actually writing the actual PDF bytes to a file stream.
            PdfWriter.getInstance(document, byteArrayOutputStream);
            document.open();

            document.add(new Paragraph(user.getName() + "'s expense summary:",
                                 FontFactory.getFont(FontFactory.COURIER, 18)));
            document.add(new Paragraph("Email: "+user.getEmail()));
            document.add((new Paragraph(" ")));

            PdfPTable table=new PdfPTable(3);
            table.addCell("Date");
            table.addCell("Category");
            table.addCell("Amount");

            double total=0.0;


            for(Expense e: expensesList) {
                table.addCell(e.getDate().toLocalDate().toString());
                Category category = categoryServices.getCategoryById(e.getCategoryId());
                String categoryName = category != null ? category.getName() : "Not Found!";
                table.addCell(categoryName);
                table.addCell(e.getAmt().toString());

                total += e.getAmt().doubleValue();
            }
            document.add(table);
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Total expense: "+total+"/-",FontFactory.getFont(FontFactory.HELVETICA_BOLD)));
            document.close();
            return byteArrayOutputStream.toByteArray();

        }
        catch (Exception e){
            throw new RuntimeException("Error generating PDF!",e);
        }
    }
}
