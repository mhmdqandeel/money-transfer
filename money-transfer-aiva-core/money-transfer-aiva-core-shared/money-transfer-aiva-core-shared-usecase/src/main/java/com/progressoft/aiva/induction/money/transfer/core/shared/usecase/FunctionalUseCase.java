package com.progressoft.aiva.induction.money.transfer.core.shared.usecase;

/**
 * @author By **Saif Al-Naimat**
 * @at **15:21, Monday, 4/20/26**
 */
public interface FunctionalUseCase<REQ, RES> {

    RES execute(REQ request);

}
