package org.scarlett.loan.domain.model.state;

import org.scarlett.loan.domain.model.LoanView;
import org.scarlett.loan.domain.service.policy.Policy;

public interface LoanState {
    LoanStatus getStatus();

    LoanState activate(LoanView loanView, Policy... policies);

    LoanState cancel(LoanView loanView, Policy... policies);

    LoanState finish(LoanView loanView, Policy... policies);

    LoanState applyPayment(LoanView loanView, Policy... policies);

    LoanState verify(LoanView loanView, Policy... policies);
}
