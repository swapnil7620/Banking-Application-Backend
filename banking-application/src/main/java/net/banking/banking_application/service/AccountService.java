package net.banking.banking_application.service;

import net.banking.banking_application.dto.AccountDto;

import java.util.List;

public interface AccountService {
    AccountDto createAccount(AccountDto accountDto);
    AccountDto getAccountById(Long id);
    AccountDto getAccountHolderName(String accountHolderName);
    AccountDto deposit(Long id,double amount);
    AccountDto withdraw(Long id, double amount);
    List<AccountDto> getAllAccount();
    void deleteAccount(Long id);
}
