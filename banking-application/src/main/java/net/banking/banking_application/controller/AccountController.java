package net.banking.banking_application.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import net.banking.banking_application.dto.AccountDto;
import net.banking.banking_application.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
@Validated
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    // Create Account
    @PostMapping("/add")
    public ResponseEntity<AccountDto> addAccount(
            @Valid @RequestBody AccountDto accountDto) {
        AccountDto savedAccount = accountService.createAccount(accountDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedAccount);
    }

    // Get Account by ID
    @GetMapping("/getAccount/{id}")
    public ResponseEntity<AccountDto> getAccountById(@PathVariable @Positive(message = "Id must be greater than 0") Long id) {
        AccountDto accountDto = accountService.getAccountById(id);
        return ResponseEntity.ok(accountDto);
    }

    // Get Account by Name
    @GetMapping("/getAccountByName/{accountHolderName}")
    public ResponseEntity<AccountDto> getAccountByName(@PathVariable String accountHolderName) {
        AccountDto accountDto = accountService.getAccountHolderName(accountHolderName);
        return ResponseEntity.ok(accountDto);
    }

    // Deposit Amount
    @PutMapping("/deposit/{id}")
    public ResponseEntity<AccountDto> depositAmount(
            @PathVariable @Positive(message = "Id must be greater than 0") Long id,
            @RequestBody Map<String, Double> request) {

        Double amount = request.get("amount");
        AccountDto accountDto = accountService.deposit(id, amount);
        return ResponseEntity.ok(accountDto);
    }

    // Withdraw Amount
    @PutMapping("/withdraw/{id}")
    public ResponseEntity<AccountDto> withdraw(
            @PathVariable @Positive(message = "Id must be greater than 0") Long id,
            @RequestBody Map<String, Double> request) {

        Double amount = request.get("amount");
        AccountDto accountDto = accountService.withdraw(id, amount);
        return ResponseEntity.ok(accountDto);
    }

    // Get All Accounts
    @GetMapping("/getAllAccounts")
    public ResponseEntity<List<AccountDto>> getAllAccounts() {
        List<AccountDto> accounts = accountService.getAllAccount();
        return ResponseEntity.ok(accounts);
    }

    // Delete Account by ID
    @DeleteMapping("/deleteById/{id}")
    public ResponseEntity<String> deleteById(@PathVariable @Positive(message = "Id must be greater than 0") Long id) {
        accountService.deleteAccount(id);
        return ResponseEntity.ok("Account successfully deleted");
    }
}
