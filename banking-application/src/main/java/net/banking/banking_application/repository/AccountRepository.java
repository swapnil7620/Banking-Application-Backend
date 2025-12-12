package net.banking.banking_application.repository;

import net.banking.banking_application.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountRepository  extends JpaRepository<Account,Long> {

    Optional<Account> findByAccountHolderName(String accountHolderName);
}
