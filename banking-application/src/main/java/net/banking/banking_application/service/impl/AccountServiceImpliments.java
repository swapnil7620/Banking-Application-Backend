package net.banking.banking_application.service.impl;

import net.banking.banking_application.dto.AccountDto;
import net.banking.banking_application.entity.Account;
import net.banking.banking_application.exception.AccountException;
import net.banking.banking_application.mapper.AccountMapper;
import net.banking.banking_application.repository.AccountRepository;
import net.banking.banking_application.service.AccountService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpliments  implements AccountService {
    private AccountRepository accountRepository;


    public AccountServiceImpliments(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountDto createAccount(AccountDto accountDto) {

        Account account = AccountMapper.maptoAccount(accountDto); // coming from dto
        Account savedAccount = accountRepository.save(account);
        return  AccountMapper.maptoAccountDto(savedAccount); // sending back to dto

    }

    @Override
    public AccountDto getAccountById(Long id) {
        Account account =
                accountRepository.findById(id).
                orElseThrow(()->new AccountException("Account does not exist "));
        return AccountMapper.maptoAccountDto(account);
    }

    @Override
    public AccountDto getAccountHolderName(String accountHolderName) {
         Account account = accountRepository.findByAccountHolderName(accountHolderName).orElseThrow(
                 ()-> new AccountException("AccountHolderName doest not exist"));
        return  AccountMapper.maptoAccountDto(account);
    }

    @Override
    public AccountDto deposit(Long id,double amount) {
        Account account =
                accountRepository.findById(id).
                        orElseThrow(()->new AccountException("Account does not exist "));

      if(amount <=0){
         throw  new AccountException("amount cannot be less than or equal to 0");
      }
        double total=  account.getBalance() +amount;
        account.setBalance(total);
        Account savedAccount = accountRepository.save(account);
        return AccountMapper.maptoAccountDto(savedAccount);
    }

    @Override
    public AccountDto withdraw(Long id, double amount) {
        Account account =
                accountRepository.findById(id).
                        orElseThrow(()->new AccountException("Account does not exist "));

        if(account.getBalance() < amount) {
            throw new AccountException("Insufficient  balance  amount");
        }
        if (amount <=0){
            throw new AccountException(" amount must be greater than 0");
        }
            double total = account.getBalance() - amount;
            account.setBalance(total);
            Account savedAccount = accountRepository.save(account);
            return AccountMapper.maptoAccountDto(savedAccount);
        }

    @Override
    public List<AccountDto> getAllAccount() {
        List<Account> accountsList = accountRepository.findAll();
        return accountsList.stream().map(AccountMapper::maptoAccountDto).
                collect(Collectors.toList());
    }

    @Override
    public void deleteAccount(Long id) {
        Account account =
                accountRepository.findById(id).
                        orElseThrow(()->new AccountException("Account does not exist "+id));

        accountRepository.deleteById(id);
    }

}
