package com.example.eligibility.dto;

public class EligibilityResponseDto {

    private String customerExternalId;
    private String productCode;
    private String status;

    public String getCustomerExternalId() { return customerExternalId; }
    public void setCustomerExternalId(String customerExternalId) { this.customerExternalId = customerExternalId; }

    public String getProductCode() { return productCode; }
    public void setProductCode(String productCode) { this.productCode = productCode; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
