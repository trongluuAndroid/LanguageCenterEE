package mypack.dto;

import java.math.BigDecimal;
import java.util.Date;

public class PaymentDTO {
   
    private Integer invoiceID;
    private String paymentMethod;
    private Date paymentDate;
    private BigDecimal amount;
    private boolean status;

    public PaymentDTO() {}

    public PaymentDTO( Integer invoiceID, String paymentMethod, Date paymentDate, BigDecimal amount, boolean status) {
        
        this.invoiceID = invoiceID;
        this.paymentMethod = paymentMethod;
        this.paymentDate = paymentDate;
        this.amount = amount;
        this.status = status;
    }



    public Integer getInvoiceID() {
        return invoiceID;
    }

    public void setInvoiceID(Integer invoiceID) {
        this.invoiceID = invoiceID;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public Date getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
