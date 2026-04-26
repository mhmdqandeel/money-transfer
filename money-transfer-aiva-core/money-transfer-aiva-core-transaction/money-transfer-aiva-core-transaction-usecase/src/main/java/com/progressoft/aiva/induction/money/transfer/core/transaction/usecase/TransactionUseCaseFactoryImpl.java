package com.progressoft.aiva.induction.money.transfer.core.transaction.usecase;

import com.progressoft.aiva.induction.money.transfer.core.account.factory.domain.AccountUseCaseDomainFactory;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageRequest;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageResponse;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.TransactionUseCaseFactory;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.request.ListTransactionsRequest;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.request.MakeTransactionRequest;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.response.TransactionDto;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.AmountValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.function.BeneficiaryValidator;
import com.progressoft.aiva.induction.money.transfer.core.transaction.usecase.main.ListTransactionsUseCase;
import com.progressoft.aiva.induction.money.transfer.core.transaction.usecase.main.MakeTransactionUseCase;

import java.util.List;

/**
 * @author By **Saif Al-Naimat**
 * @at **15:39, Sunday, 4/26/26**
 */
public class TransactionUseCaseFactoryImpl implements TransactionUseCaseFactory {

    private final MakeTransactionUseCase makeTransactionUseCase;
    private final ListTransactionsUseCase listTransactionsUseCase;

    public TransactionUseCaseFactoryImpl(AmountValidator amountValidator,
                                         List<BeneficiaryValidator> beneficiaryValidators,
                                         AccountUseCaseDomainFactory accountUseCaseDomainFactory,
                                         TransactionDao transactionDao) {
        this.makeTransactionUseCase = new MakeTransactionUseCase(amountValidator,
                beneficiaryValidators,
                accountUseCaseDomainFactory,
                transactionDao);
        this.listTransactionsUseCase = new ListTransactionsUseCase(transactionDao);
    }

    @Override
    public FunctionalUseCase<MakeTransactionRequest, String> makeTransactionUseCase() {
        return makeTransactionUseCase;
    }

    @Override
    public FunctionalUseCase<PageRequest<ListTransactionsRequest>, PageResponse<TransactionDto>> listTransactionsUseCase() {
        return listTransactionsUseCase;
    }
}
