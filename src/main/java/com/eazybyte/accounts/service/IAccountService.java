package com.eazybyte.accounts.service;

import com.eazybyte.accounts.dto.AccountsDto;
import com.eazybyte.accounts.dto.CustomerDto;
import com.eazybyte.accounts.exception.ResourceNotFoundException;

public interface IAccountService {
    void createAccount(CustomerDto cutomerDto);

    /**
     *
     * @param mobileNumber -Input Mobile Number
     * @return Accounts Details Based on a given mobile Number
     */
    CustomerDto fetchAccount(String mobileNumber) throws ResourceNotFoundException;

    /**
     *
     * @param accountNumber -Input Account Number
     * @return Accounts Details Based on a given account Number
     */
    AccountsDto fetchAccountByAccountNumber(Long accountNumber) throws ResourceNotFoundException;

    /**
     *
     * @param customerDto - CustomerDto Object with updated details
     * @return boolean indicating if the update is successful
     */
    boolean updateAccount(CustomerDto customerDto);

    boolean deleteAccount(String mobileNumber);
}


