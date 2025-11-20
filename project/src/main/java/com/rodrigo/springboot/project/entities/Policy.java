package com.rodrigo.springboot.project.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "policies")
public class Policy {

    // Parámetros

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "policy_number")
    private Long policyNumber;

    @Column(name = "policy_type")
    @NotNull
    @NotEmpty
    private String policyType;

    @NotNull
    @Min(value = 1)
    private Double premium;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonBackReference
    private User user;

    // Constructores

    public Policy() {
    }

    public Policy(String policyType, @NotNull @Min(1) Double premium, User user) {
        this.policyType = policyType;
        this.premium = premium;
        this.user = user;
    }

    // Getters y setters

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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "{policyNumber=" + policyNumber + ", policyType=" + policyType + ", premium=" + premium + "}";
    }

    // hasCode y equals para comparar por el valor de los parámetros y no por
    // instancia.

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((policyNumber == null) ? 0 : policyNumber.hashCode());
        result = prime * result + ((policyType == null) ? 0 : policyType.hashCode());
        result = prime * result + ((premium == null) ? 0 : premium.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Policy other = (Policy) obj;
        if (policyNumber == null) {
            if (other.policyNumber != null)
                return false;
        } else if (!policyNumber.equals(other.policyNumber))
            return false;
        if (policyType == null) {
            if (other.policyType != null)
                return false;
        } else if (!policyType.equals(other.policyType))
            return false;
        if (premium == null) {
            if (other.premium != null)
                return false;
        } else if (!premium.equals(other.premium))
            return false;
        return true;
    }

}
