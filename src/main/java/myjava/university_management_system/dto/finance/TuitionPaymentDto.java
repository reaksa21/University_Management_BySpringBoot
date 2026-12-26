package myjava.university_management_system.dto.finance;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TuitionPaymentDto {

    private Long paymentId;
    private String receiptNumber;
    private Long invoiceId;
    private String entryType;
    private BigDecimal amount;
    private String currencyCode;
    private BigDecimal exchangeRateToUsd;
    private LocalDate paymentDate;
    private String paymentMethod;
    private String transactionRef;
    private String notes;
    private Long receivedBy;

    public Long getPaymentId() { return paymentId; }
    public void setPaymentId(Long paymentId) { this.paymentId = paymentId; }
    public String getReceiptNumber() { return receiptNumber; }
    public void setReceiptNumber(String receiptNumber) { this.receiptNumber = receiptNumber; }
    public Long getInvoiceId() { return invoiceId; }
    public void setInvoiceId(Long invoiceId) { this.invoiceId = invoiceId; }
    public String getEntryType() { return entryType; }
    public void setEntryType(String entryType) { this.entryType = entryType; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getCurrencyCode() { return currencyCode; }
    public void setCurrencyCode(String currencyCode) { this.currencyCode = currencyCode; }
    public BigDecimal getExchangeRateToUsd() { return exchangeRateToUsd; }
    public void setExchangeRateToUsd(BigDecimal exchangeRateToUsd) { this.exchangeRateToUsd = exchangeRateToUsd; }
    public LocalDate getPaymentDate() { return paymentDate; }
    public void setPaymentDate(LocalDate paymentDate) { this.paymentDate = paymentDate; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public String getTransactionRef() { return transactionRef; }
    public void setTransactionRef(String transactionRef) { this.transactionRef = transactionRef; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public Long getReceivedBy() { return receivedBy; }
    public void setReceivedBy(Long receivedBy) { this.receivedBy = receivedBy; }
}