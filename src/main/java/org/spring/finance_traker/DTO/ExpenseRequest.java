package org.spring.finance_traker.DTO;

import java.math.BigDecimal;

public class ExpenseRequest {

    private String title;
    private BigDecimal amt;
    private String categoryName;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public BigDecimal getAmt() {
        return amt;
    }

    public void setAmt(BigDecimal    amt) {
        this.amt = amt;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
}
