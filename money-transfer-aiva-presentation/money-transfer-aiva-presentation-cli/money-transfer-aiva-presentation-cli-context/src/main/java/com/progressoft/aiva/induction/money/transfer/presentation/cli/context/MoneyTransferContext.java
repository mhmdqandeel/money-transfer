package com.progressoft.aiva.induction.money.transfer.presentation.cli.context;

import com.progressoft.aiva.induction.money.transfer.core.account.dao.AccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.dao.in.memory.InMemoryAccountDao;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.AccountUseCaseFactory;
import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.AccountUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.account.usecase.AccountUseCaseDomainFactoryImpl;
import com.progressoft.aiva.induction.money.transfer.core.account.usecase.AccountUseCaseFactoryImpl;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.ApplicationException;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.in.memory.InMemoryTransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.TransactionUseCaseFactory;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.AmountValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.BeneficiaryValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl.DefaultAliasBeneficiaryValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl.JordanAmountValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl.JordanIbanBeneficiaryValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.impl.JordanMobileNumberBeneficiaryValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.usecase.TransactionUseCaseFactoryImpl;
import com.progressoft.aiva.induction.money.transfer.presentation.cli.app.CLIApp;

import java.util.ArrayList;
import java.util.List;

/**
 * @author By **Saif Al-Naimat**
 * @at **11:12, Monday, 4/27/26**
 */
public class MoneyTransferContext {

    private final static int MIN_ALIAS_LENGTH = 5;
    private final static int MAX_ALIAS_LENGTH = 20;


    public static void initializeAndRun() {
        AccountDao accountDao = new InMemoryAccountDao(new ArrayList<>());
        TransactionDao transactionDao = new InMemoryTransactionDao(new ArrayList<>());
        AmountValidator amountValidator = new JordanAmountValidator();
        List<BeneficiaryValidator> beneficiaryValidatorList = List.of(
                new DefaultAliasBeneficiaryValidator(MIN_ALIAS_LENGTH, MAX_ALIAS_LENGTH),
                new JordanIbanBeneficiaryValidator(),
                new JordanMobileNumberBeneficiaryValidator()
        );
        AccountUseCaseDomainFactory accountUseCaseDomainFactory = new AccountUseCaseDomainFactoryImpl(accountDao);

        AccountUseCaseFactory accountUseCaseFactory = new AccountUseCaseFactoryImpl(accountDao);

        TransactionUseCaseFactory transactionUseCaseFactory = new TransactionUseCaseFactoryImpl(
                amountValidator,
                beneficiaryValidatorList,
                accountUseCaseDomainFactory,
                transactionDao
        );
        CLIApp cliApp = new CLIApp(accountUseCaseFactory, transactionUseCaseFactory);

        try {
            cliApp.run();

        } catch (ApplicationException e) {
            System.out.println(e.getError().getCode() + ": " + e.getError().getMessage());
        }
    }

}
