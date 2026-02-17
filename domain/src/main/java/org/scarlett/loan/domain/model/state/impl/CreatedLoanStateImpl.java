package org.scarlett.loan.domain.model.state.impl;

import org.scarlett.loan.domain.model.LoanView;
import org.scarlett.loan.domain.model.state.LoanState;
import org.scarlett.loan.domain.model.state.LoanStatus;
import org.scarlett.loan.domain.service.policy.Policy;

public class CreatedLoanStateImpl implements LoanState {

    @Override
    public LoanStatus getStatus() {
        return LoanStatus.CREATED;
    }

    @Override
    public LoanState activate(LoanView loanView, Policy... policies) {
        throw new RuntimeException("cannot be activated without verification");
    }

    @Override
    public LoanState cancel(LoanView loanView, Policy... policies) {
        return null;
    }

    @Override
    public LoanState finish(LoanView loanView, Policy... policies) {
        return null;
    }

    @Override
    public LoanState applyPayment(LoanView loanView, Policy... policies) {
        throw new RuntimeException("payment cannot be applied! Loan is not activated yet");
    }

    @Override
    public LoanState verify(LoanView loanView, Policy... policies) {
        return null;
    }
}
