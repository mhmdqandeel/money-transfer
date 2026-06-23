package com.progressoft.aiva.induction.money.transfer.core.transaction.usecase;

import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.AccountUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.RevertedTransactionUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.TransactionExecuter;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageRequest;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageResponse;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.TransactionUseCaseFactory;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.ListTransactionsRequest;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.MakeTransactionRequest;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.RevertTransactionRequest;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.response.TransactionDto;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.AmountValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.BeneficiaryValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.usecase.main.ListTransactionsUseCase;
import com.progressoft.aiva.induction.money.transfer.core.transaction.usecase.main.MakeTransactionUseCase;
import com.progressoft.aiva.induction.money.transfer.core.transaction.usecase.main.RevertTransactionUseCase;

import java.util.List;

public class TransactionUseCaseFactoryImpl implements TransactionUseCaseFactory {

    private final MakeTransactionUseCase makeTransactionUseCase;
    private final ListTransactionsUseCase listTransactionsUseCase;
    private final RevertTransactionUseCase revertTransactionUseCase;

    public TransactionUseCaseFactoryImpl(AmountValidator amountValidator,
                                         List<BeneficiaryValidator> beneficiaryValidators,
                                         AccountUseCaseDomainFactory accountUseCaseDomainFactory,
                                         TransactionDao transactionDao,
                                         RevertedTransactionUseCaseDomainFactory revertedTransactionUseCaseDomainFactory,
                                         TransactionExecuter transactionExecuter) {
        this.makeTransactionUseCase = new MakeTransactionUseCase(amountValidator,
                beneficiaryValidators,
                accountUseCaseDomainFactory,
                transactionDao,
                transactionExecuter);
        this.listTransactionsUseCase = new ListTransactionsUseCase(transactionDao, revertedTransactionUseCaseDomainFactory);
        this.revertTransactionUseCase = new RevertTransactionUseCase(revertedTransactionUseCaseDomainFactory, transactionDao, transactionExecuter);
    }

    @Override
    public FunctionalUseCase<MakeTransactionRequest, String> makeTransactionUseCase() {
        return makeTransactionUseCase;
    }

    @Override
    public FunctionalUseCase<PageRequest<ListTransactionsRequest>, PageResponse<TransactionDto>> listTransactionsUseCase() {
        return listTransactionsUseCase;
    }

    @Override
    public FunctionalUseCase<RevertTransactionRequest, String> revertTransactionUseCase() {
        return revertTransactionUseCase;
    }
}
