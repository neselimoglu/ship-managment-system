package classes;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Invoice {

    private Integer invoiceId;
    private Integer ticketId;
    private String invoiceNumber;
    private BigDecimal totalAmount;
    private LocalDateTime issueDate;

    public Invoice() {}

    public Invoice(Integer invoiceId, Integer ticketId, String invoiceNumber, BigDecimal totalAmount, LocalDateTime issueDate) {
        this.invoiceId = invoiceId;
        this.ticketId = ticketId;
        this.invoiceNumber = invoiceNumber;
        this.totalAmount = totalAmount;
        this.issueDate = issueDate;
    }

    public Integer getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(Integer invoiceId) {
        this.invoiceId = invoiceId;
    }

    public Integer getTicketId() {
        return ticketId;
    }

    public void setTicketId(Integer ticketId) {
        this.ticketId = ticketId;
    }

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public LocalDateTime getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDateTime issueDate) {
        this.issueDate = issueDate;
    }

}
