package com.progressoft.aiva.induction.money.transfer.core.shared.usecase;

public interface FunctionalUseCase<REQ, RES> {

    RES execute(REQ request);

}
