package net.banking.banking_application.mapper;

import net.banking.banking_application.dto.AccountDto;
import net.banking.banking_application.entity.Account;

public class AccountMapper {
    public static Account maptoAccount(AccountDto accountDto){
    /*
        Account account = new Account(
                accountDto.getId(),
                accountDto.getAccountHolderName(),
                accountDto.getBalance()
        );
        return  account;

     */
        Account account = new Account(
                accountDto.id(),
                accountDto.accountHolderName(),
                accountDto.balance()
        );
        return  account;
    }

    public static  AccountDto maptoAccountDto(Account account){

        AccountDto accountDto = new AccountDto(
                account.getId(),
                account.getAccountHolderName(),
                account.getBalance()
        );
        return  accountDto;
    }
}
