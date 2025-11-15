// src/main/java/mypack/dto/MoMoIPNModel.java
package mypack.dto;

import jakarta.json.bind.annotation.JsonbProperty;

public class MoMoIPNModel {

    @JsonbProperty("partnerCode")
    private String partnerCode;

    @JsonbProperty("orderId")
    private String orderId;

    @JsonbProperty("requestId")
    private String requestId;

    @JsonbProperty("amount")
    private long amount;

    @JsonbProperty("orderInfo")
    private String orderInfo;

    @JsonbProperty("orderType")
    private String orderType;

    @JsonbProperty("transId")
    private long transId;

    @JsonbProperty("resultCode")
    private int resultCode;

    @JsonbProperty("message")
    private String message;

    @JsonbProperty("payType")
    private String payType;

    @JsonbProperty("responseTime")
    private long responseTime;

    @JsonbProperty("extraData")
    private String extraData;

    @JsonbProperty("signature")
    private String signature;

    // --- GETTERS & SETTERS ---

    public String getPartnerCode() { return partnerCode; }
    public void setPartnerCode(String partnerCode) { this.partnerCode = partnerCode; }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }

    public long getAmount() { return amount; }
    public void setAmount(long amount) { this.amount = amount; }

    public String getOrderInfo() { return orderInfo; }
    public void setOrderInfo(String orderInfo) { this.orderInfo = orderInfo; }

    public String getOrderType() { return orderType; }
    public void setOrderType(String orderType) { this.orderType = orderType; }

    public long getTransId() { return transId; }
    public void setTransId(long transId) { this.transId = transId; }

    public int getResultCode() { return resultCode; }
    public void setResultCode(int resultCode) { this.resultCode = resultCode; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getPayType() { return payType; }
    public void setPayType(String payType) { this.payType = payType; }

    public long getResponseTime() { return responseTime; }
    public void setResponseTime(long responseTime) { this.responseTime = responseTime; }

    public String getExtraData() { return extraData; }
    public void setExtraData(String extraData) { this.extraData = extraData; }

    public String getSignature() { return signature; }
    public void setSignature(String signature) { this.signature = signature; }
}