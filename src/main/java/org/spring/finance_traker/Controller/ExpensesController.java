package org.spring.finance_traker.Controller;

import org.spring.finance_traker.DTO.ExpenseRequest;
import org.spring.finance_traker.Model.Expense;
import org.spring.finance_traker.Model.User;
import org.spring.finance_traker.Model.UserPrincipal;
import org.spring.finance_traker.Services.ExpensesServices;
import org.spring.finance_traker.Services.PdfExportServices;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.swing.*;
import java.util.List;

@RestController
@RequestMapping("/expenses")
@PreAuthorize("hasRole('USER')")
public class ExpensesController {

    private final ExpensesServices expensesServices;
    private final PdfExportServices pdfExportServices;

    public ExpensesController(ExpensesServices expensesServices, PdfExportServices pdfExportServices) {
        this.expensesServices = expensesServices;
        this.pdfExportServices = pdfExportServices;
    }

    @GetMapping
    public ResponseEntity<List<Expense>> getAllExpense(@AuthenticationPrincipal UserPrincipal userPrincipal){
        return ResponseEntity.ok(expensesServices.getAllExpense(userPrincipal.getUser()));
    }


    @PostMapping()
    public ResponseEntity<Expense> addExpense(@AuthenticationPrincipal UserPrincipal userPrincipal, @RequestBody ExpenseRequest expenseRequest) {

        Expense savedExpense=expensesServices.addExpense(userPrincipal.getUser().getId(), expenseRequest);
        if(savedExpense==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(savedExpense);
    }

        @PutMapping
        public ResponseEntity<Expense> updateExpense(@AuthenticationPrincipal UserPrincipal userPrincipal, @RequestBody Expense expense){
            Expense expense1= expensesServices.getExpense(expense.getId());
            if(expense1==null){
                return ResponseEntity.notFound().build();
            }
            if(!userPrincipal.getUser().getId().equals(expense1.getUserId())){
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }
            return ResponseEntity.ok(expensesServices.updateExpense(expense));
        }

    @DeleteMapping
    public ResponseEntity<?> deleteAllExpense(@AuthenticationPrincipal UserPrincipal userPrincipal){
        List<Expense> expenseStored= expensesServices.getAllExpense(userPrincipal.getUser());
        if(expenseStored.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        expensesServices.deleteAllExpense(userPrincipal.getUser());
        return ResponseEntity.ok("All Expense Deleted!");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteExpenseById(@AuthenticationPrincipal UserPrincipal userPrincipal,@PathVariable String id){
        Expense expense= expensesServices.getExpense(id);
        if(expense==null){
            return ResponseEntity.notFound().build();
        }
        if(expense.getUserId().equals(userPrincipal.getUser().getId())){
            expensesServices.deleteExpense(id);
            return ResponseEntity.ok("Expense Deleted!");
        }
        return ResponseEntity.status(403).body("Access Denied");

    }

    @GetMapping("/pdf")
    public ResponseEntity<byte[]> downloadExpensePdf(@AuthenticationPrincipal UserPrincipal userPrincipal){
        User user= userPrincipal.getUser();
        List<Expense> expensesList= expensesServices.getAllExpense(user);
        byte[] pdfByte= pdfExportServices.generatePdf(expensesList, user);
        HttpHeaders httpHeaders=new HttpHeaders();
        httpHeaders.setContentType(MediaType.APPLICATION_PDF);
        httpHeaders.setContentDispositionFormData("attachment", "expense-summary.pdf");
        return new ResponseEntity<>(pdfByte,httpHeaders,HttpStatus.OK);

    }








}

