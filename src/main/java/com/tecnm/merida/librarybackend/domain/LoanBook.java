package com.tecnm.merida.librarybackend.domain;

public class LoanBook {
    private Integer bookId;
    private Integer quantity;
    private Integer loanDays;
    private Boolean active;

    public Integer getBookId() { return bookId; }
    public void setBookId(Integer bookId) { this.bookId = bookId; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Integer getLoanDays() { return loanDays; }
    public void setLoanDays(Integer loanDays) { this.loanDays = loanDays; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
}