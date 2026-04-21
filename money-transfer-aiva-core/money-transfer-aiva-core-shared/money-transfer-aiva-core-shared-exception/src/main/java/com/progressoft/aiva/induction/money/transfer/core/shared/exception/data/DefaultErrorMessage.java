package com.progressoft.aiva.induction.money.transfer.core.shared.exception.data;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

/**
 * @author By **Saif Al-Naimat**
 * @at **16:34, Sunday, 4/19/26**
 */
@Getter
@AllArgsConstructor(staticName = "of")
@EqualsAndHashCode
public class DefaultErrorMessage implements ErrorMessage {
    private final String code;
    private final String message;
}
