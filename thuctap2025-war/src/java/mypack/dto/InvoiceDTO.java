package mypack.dto;

import java.math.BigDecimal;
import java.util.Date;

public class InvoiceDTO {
   private Integer invoiceID;
    private int classID;
    
    private int userID;

   private BigDecimal amount;

    private Date invoiceDate;

    // ✅ Constructors
    public InvoiceDTO() {}

    public InvoiceDTO( int classID, int userID, BigDecimal amount, Date invoiceDate) {
       
        this.classID = classID;
        
        this.userID = userID;
        
        this.amount = amount;
        this.invoiceDate = invoiceDate;
    }


    public int getClassID() {
        return classID;
    }

    public void setClassID(int classID) {
        this.classID = classID;
    }



    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }



    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Date getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(Date invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public Integer getInvoiceID() {
        return invoiceID;
    }

    public void setInvoiceID(Integer invoiceID) {
        this.invoiceID = invoiceID;
    }

  
}
