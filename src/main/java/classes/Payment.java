package classes;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Payment {

    private Integer paymentId;
    private Integer invoiceId;
    private Integer paymentMethodId;
    private LocalDateTime paymentDate;
    private BigDecimal amount;
    private String transactionReference;

    private boolean isActive = true;

    public Payment() {}

    public Payment(Integer paymentId, Integer invoiceId, Integer paymentMethodId, LocalDateTime paymentDate, BigDecimal amount, String transactionReference, boolean isActive) {
        this.paymentId = paymentId;
        this.invoiceId = invoiceId;
        this.paymentMethodId = paymentMethodId;
        this.paymentDate = paymentDate;
        this.amount = amount;
        this.transactionReference = transactionReference;
        this.isActive = isActive;
    }

    public Integer getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Integer paymentId) {
        this.paymentId = paymentId;
    }

    public Integer getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(Integer invoiceId) {
        this.invoiceId = invoiceId;
    }

    public Integer getPaymentMethodId() {
        return paymentMethodId;
    }

    public void setPaymentMethodId(Integer paymentMethodId) {
        this.paymentMethodId = paymentMethodId;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDateTime paymentDate) {
        this.paymentDate = paymentDate;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    public void setTransactionReference(String transactionReference) {
        this.transactionReference = transactionReference;
    }


    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
