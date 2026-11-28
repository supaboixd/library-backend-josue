package com.tecnm.merida.librarybackend.domain;

import java.time.LocalDateTime;
import java.util.List;

public class Loan {
    private Integer loanId;
    private String readerId;
    private LocalDateTime loanDate;
    private LocalDateTime returnDate;
    private String comment;
    private String status;
    private List<LoanBook> items;

    public Integer getLoanId() { return loanId; }
    public void setLoanId(Integer loanId) { this.loanId = loanId; }

    public String getReaderId() { return readerId; }
    public void setReaderId(String readerId) { this.readerId = readerId; }

    public LocalDateTime getLoanDate() { return loanDate; }
    public void setLoanDate(LocalDateTime loanDate) { this.loanDate = loanDate; }

    public LocalDateTime getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDateTime returnDate) { this.returnDate = returnDate; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public List<LoanBook> getItems() { return items; }
    public void setItems(List<LoanBook> items) { this.items = items; }
}