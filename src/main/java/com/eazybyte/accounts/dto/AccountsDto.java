package com.eazybyte.accounts.dto;

import jakarta.validation.constraints.Pattern;

public class AccountsDto {
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Account No Must be 10 digits")
    private Long accountNumber;

    private String accountType;

    private String branchAddress;

    public AccountsDto() {
    }

    public AccountsDto(Long accountNumber, String accountType, String branchAddress) {
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.branchAddress = branchAddress;
    }

    public Long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(Long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public String getBranchAddress() {
        return branchAddress;
    }

    public void setBranchAddress(String branchAddress) {
        this.branchAddress = branchAddress;
    }
}
