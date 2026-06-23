package com.progressoft.aiva.induction.money.transfer.presentation.web.exception.handler;

import com.progressoft.aiva.induction.money.transfer.core.shared.exception.ApplicationException;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.BadRequestException;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.NotAcceptableException;
import com.progressoft.aiva.induction.money.transfer.core.shared.exception.data.ErrorMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice(annotations = OnlyCodeHandler.class)
@Slf4j
public class OnlyCodeExceptionHandler{

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorResponse> handleBadRequestException(BadRequestException exception){
        ErrorMessage error = exception.getError();
        return ResponseEntity.badRequest()
                .body(new ErrorResponse(
                        LocalDateTime.now(),
                        error.getCode(),
                        error.getMessage()
                ));
    }

    @ExceptionHandler(NotAcceptableException.class)
    public ResponseEntity<ErrorResponse> handleNotAcceptableException(NotAcceptableException exception){
        ErrorMessage error = exception.getError();
        return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE)
                .body(new ErrorResponse(
                        LocalDateTime.now(),
                        error.getCode(),
                        error.getMessage()
                ));
    }

    @ExceptionHandler(ApplicationException.class)
    public ResponseEntity<ErrorResponse> handleApplicationException(ApplicationException exception){
        ErrorMessage error = exception.getError();
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT)
                .body(new ErrorResponse(
                        LocalDateTime.now(),
                        error.getCode(),
                        error.getMessage()
                ));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception exception){
        log.error(exception.getMessage(), exception);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse(
                        LocalDateTime.now(),
                        "500",
                        "Unknown Error"
                ));
    }


}