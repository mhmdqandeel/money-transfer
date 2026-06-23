package com.progressoft.aiva.induction.money.transfer.core.account.dao.jpa;

import com.progressoft.aiva.induction.money.transfer.core.account.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, String> {
    Optional<Account> findByAccountNumber(String accountNumber);

    boolean existsByAccountNumber(String accountNumber);
}
