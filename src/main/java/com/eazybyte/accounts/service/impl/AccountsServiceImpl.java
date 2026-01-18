package com.eazybyte.accounts.service.impl;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eazybyte.accounts.constants.AccountsConstants;
import com.eazybyte.accounts.dto.AccountsDto;
import com.eazybyte.accounts.dto.CustomerDto;
import com.eazybyte.accounts.entity.Accounts;
import com.eazybyte.accounts.entity.Customer;
import com.eazybyte.accounts.exception.CustomerAlreadyExistsException;
import com.eazybyte.accounts.exception.ResourceNotFoundException;
import com.eazybyte.accounts.mapper.AccountsMapper;
import com.eazybyte.accounts.mapper.CustomerMapper;
import com.eazybyte.accounts.repository.AccountsRepository;
import com.eazybyte.accounts.repository.CustomerRepository;
import com.eazybyte.accounts.service.IAccountService;

@Service
public class AccountsServiceImpl implements IAccountService {

    private final AccountsRepository accountRepository;
    private final CustomerRepository customerRepository;

    public AccountsServiceImpl(AccountsRepository accountRepository, CustomerRepository customerRepository) {
        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
    }
    @Override
    public void createAccount(CustomerDto customerDto) {
        Customer customer= CustomerMapper.mapToCustomer(customerDto,new Customer());
        Optional<Customer> optionalCustomer=customerRepository.findByMobileNumber(customerDto.getMobileNumber());
        if(optionalCustomer.isPresent())
        {
            throw new CustomerAlreadyExistsException("CustomerAlready Existed with the given number"+customerDto.getMobileNumber());
        }
        customer.setCreatedAt(LocalDateTime.now());
        customer.setCreatedBy("Anonymous");
        Customer savedCustomer=customerRepository.save(customer);
        accountRepository.save(createNewAccount(savedCustomer));
    }

    @Override
    public CustomerDto fetchAccount(String mobileNumber) throws ResourceNotFoundException {

        Customer customer=customerRepository.findByMobileNumber(mobileNumber).orElseThrow(()->new ResourceNotFoundException("Customer","mobileNumber",mobileNumber));
        Accounts accounts=accountRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(()->new ResourceNotFoundException("Account","customerId",customer.getCustomerId().toString()));
        CustomerDto customerDto=CustomerMapper.mapToCustomerDto(customer, new CustomerDto());
        customerDto.setAccountsDto(AccountsMapper.mapToAccountsDto(accounts, new AccountsDto()));
        return customerDto;
    }

    @Override
    public AccountsDto fetchAccountByAccountNumber(Long accountNumber) throws ResourceNotFoundException {
        Accounts accounts = accountRepository.findById(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Account", "accountNumber", accountNumber.toString()));
        return AccountsMapper.mapToAccountsDto(accounts, new AccountsDto());
    }

    @Override
    public boolean updateAccount(CustomerDto customerDto) {
        boolean isUpdated = false;
        AccountsDto accountsDto = customerDto.getAccountsDto();
        if (accountsDto != null) {
            Accounts accounts = accountRepository.findById(accountsDto.getAccountNumber()).orElse(null);
            if (accounts != null) {
                AccountsMapper.mapToAccounts(accountsDto, accounts);
                accounts = accountRepository.save(accounts);

                Long customerId = accounts.getCustomerId();
                Customer customer = customerRepository.findById(customerId).orElse(null);
                if (customer != null) {
                    CustomerMapper.mapToCustomer(customerDto, customer);
                    customerRepository.save(customer);
                    isUpdated = true;
                }
            }
        }
        return isUpdated;
    }

    private Accounts createNewAccount(Customer customer)
    {
        Accounts newAccount=new Accounts();
        newAccount.setCustomerId(customer.getCustomerId());
        long randomAccNumber= 1000000000L+new Random().nextInt(900000000);
        newAccount.setAccountNumber(randomAccNumber);
        newAccount.setAccountType(AccountsConstants.SAVINGS);
        newAccount.setBranchAddress(AccountsConstants.ADDRESS);
        newAccount.setCreatedAt(LocalDateTime.now());
        newAccount.setCreatedBy("Anonymous");
        return newAccount;

    }

    @Override
    @Transactional
    public boolean deleteAccount(String mobileNumber) {
        Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElse(null);
        if (customer == null) {
            return false;
        }
        accountRepository.deleteByCustomerId(customer.getCustomerId());
        customerRepository.deleteById(customer.getCustomerId());
        return true;
    }
}