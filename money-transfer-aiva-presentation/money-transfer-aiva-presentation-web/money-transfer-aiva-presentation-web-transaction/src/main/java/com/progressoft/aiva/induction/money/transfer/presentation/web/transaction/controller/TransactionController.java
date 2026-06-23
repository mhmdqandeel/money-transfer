package com.progressoft.aiva.induction.money.transfer.presentation.web.transaction.controller;

import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageRequest;
import com.progressoft.aiva.induction.money.transfer.core.shared.usecase.page.PageResponse;
import com.progressoft.aiva.induction.money.transfer.core.transaction.factory.TransactionUseCaseFactory;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.ListTransactionsRequest;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.MakeTransactionRequest;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request.RevertTransactionRequest;
import com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.response.TransactionDto;
import com.progressoft.aiva.induction.money.transfer.presentation.web.exception.handler.OnlyMessageHandler;
import com.progressoft.aiva.induction.money.transfer.presentation.web.transaction.controller.response.MakeTransactionResponse;
import com.progressoft.aiva.induction.money.transfer.presentation.web.transaction.controller.response.RevertTransactionResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
@OnlyMessageHandler
public class TransactionController {

    private final TransactionUseCaseFactory transactionUseCaseFactory;

    @PostMapping("/")
    public ResponseEntity<MakeTransactionResponse> makeTransactionUseCase(@RequestBody @Valid MakeTransactionRequest request) {
        String result = transactionUseCaseFactory.makeTransactionUseCase().execute(request);
        MakeTransactionResponse makeTransactionResponse = new MakeTransactionResponse(result);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(makeTransactionResponse);
    }

    @GetMapping("/")
    public ResponseEntity<PageResponse<TransactionDto>> transactionsList(@RequestParam(value = "size", required = false, defaultValue = "10") int size,
                                                                         @RequestParam(value = "page", required = false, defaultValue = "0") int page,
                                                                         @RequestParam(value = "createdFrom") Optional<Instant> createdFrom,
                                                                         @RequestParam(value = "createdTo") Optional<Instant> createdTo) {
        ListTransactionsRequest request =
                new ListTransactionsRequest(createdFrom.get(), createdTo.get());

        return ResponseEntity.ok()
                .body(transactionUseCaseFactory.listTransactionsUseCase()
                        .execute(new PageRequest<ListTransactionsRequest>(page, size, request)));
    }

    @PostMapping("/revert")
    public ResponseEntity<RevertTransactionResponse> revertTransaction(@RequestBody @Valid RevertTransactionRequest request){
        String revertedTransactionUuid = transactionUseCaseFactory.revertTransactionUseCase().execute(request);

        return ResponseEntity.ok()
                .body(new RevertTransactionResponse(revertedTransactionUuid));
    }
}