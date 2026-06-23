package com.progressoft.aiva.induction.money.transfer.core.reverted.transaction.factory.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RevertTransactionRequest(

        @NotBlank(message = "{MT.REVTRANS.UCASE.NotBlank.messages}")
        String transactionUuid,

        @NotBlank(message = "Reason is required")
        @Size(min = 3, max = 255, message = "Reason must be between 3 and 255 characters")
        String reason
) {
}