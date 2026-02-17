package org.scarlett.loan.domain.model;

import lombok.Getter;
import org.scarlett.loan.domain.vo.LoanProductId;

@Getter
public class LoanProduct {
    private int interestPercent;
    private int penaltyPercent;
    private LoanProductId loanProductId;
}
