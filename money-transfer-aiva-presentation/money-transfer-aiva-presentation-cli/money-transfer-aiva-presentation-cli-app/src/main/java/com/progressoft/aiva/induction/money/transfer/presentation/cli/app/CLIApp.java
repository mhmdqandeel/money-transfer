package com.progressoft.aiva.induction.money.transfer.presentation.cli.app;

import com.progressoft.aiva.induction.money.transfer.core.account.factory.AccountUseCaseFactory;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageRequest;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.embedded.BeneficiaryType;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.TransactionUseCaseFactory;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.request.ListTransactionsRequest;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.request.MakeTransactionRequest;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * @author By **Saif Al-Naimat**
 * @at **11:19, Monday, 4/27/26**
 */
@AllArgsConstructor
public class CLIApp {
    private final AccountUseCaseFactory accountUseCaseFactory;
    private final TransactionUseCaseFactory transactionUseCaseFactory;

    public void run() {
        accountUseCaseFactory.listAccountUseCase().execute();
        transactionUseCaseFactory.makeTransactionUseCase().execute(new MakeTransactionRequest(
                "adsfasdf",
                "Adsfasdfsdf",
                BeneficiaryType.IBAN,
                BigDecimal.ONE
        ));
        transactionUseCaseFactory.listTransactionsUseCase().execute(new PageRequest<>(0, 10, new ListTransactionsRequest(Instant.now(), Instant.now())));
    }
}
