package com.rodrigo.springboot.project.dto;

public class PolicyDTO {

    private Long policyNumber;

    private String policyType;

    private Double premium;

    private Long userId;

    public PolicyDTO() {
    }

    public PolicyDTO(String policyType, Double premium) {
        this.policyType = policyType;
        this.premium = premium;
    }

    public Long getPolicyNumber() {
        return policyNumber;
    }

    public void setPolicyNumber(Long policyNumber) {
        this.policyNumber = policyNumber;
    }

    public String getPolicyType() {
        return policyType;
    }

    public void setPolicyType(String policyType) {
        this.policyType = policyType;
    }

    public Double getPremium() {
        return premium;
    }

    public void setPremium(Double premium) {
        this.premium = premium;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    

}
