package com.progressoft.aiva.induction.money.transfer.core.transaction.usecase.main;

import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Direction;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Page;
import com.progressoft.aiva.induction.money.transfer.core.shared.dao.page.Paged;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.FunctionalUseCase;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageRequest;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageResponse;
import com.progressoft.aiva.induction.money.transfer.core.transaction.dao.TransactionDao;
import com.progressoft.aiva.induction.money.transfer.core.transaction.entity.TransactionEntity;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.request.ListTransactionsRequest;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.response.TransactionDto;
import lombok.AllArgsConstructor;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * @author By **Saif Al-Naimat**
 * @at **16:12, Sunday, 4/26/26**
 */
@AllArgsConstructor
public class ListTransactionsUseCase implements FunctionalUseCase<PageRequest<ListTransactionsRequest>, PageResponse<TransactionDto>> {

    private final TransactionDao transactionDao;

    @Override
    public PageResponse<TransactionDto> execute(PageRequest<ListTransactionsRequest> request) {
        Integer page = Optional.of(request.getPage())
                .orElse(0);
        Integer size = Optional.of(request.getSize())
                .filter(s -> s <= 100 && s > 0)
                .orElse(100);
        Instant createdFrom = Optional.ofNullable(request.getRequest().createdFrom())
                .orElse(Instant.MIN);
        Instant createdTo = Optional.ofNullable(request.getRequest().createdTo())
                .orElse(Instant.MAX);

        Paged<TransactionEntity> pagedDto = transactionDao.findAll(Page.of(page, size, Direction.ASC),
                createdFrom,
                createdTo);
        List<TransactionDto> content = pagedDto.content()
                .stream()
                .map(transactionEntity -> new TransactionDto(
                        transactionEntity.getUuid(),
                        transactionEntity.getDebitAccount().getAccountNumber(),
                        transactionEntity.getAmount(),
                        transactionEntity.getBeneficiaryValue(),
                        transactionEntity.getBeneficiaryType().name(),
                        transactionEntity.getCreatedAt()
                ))
                .toList();
        return new PageResponse<>(
                content,
                pagedDto.pageData().page(),
                pagedDto.pageData().size(),
                pagedDto.pageData().totalElements(),
                pagedDto.pageData().totalPages());
    }
}
