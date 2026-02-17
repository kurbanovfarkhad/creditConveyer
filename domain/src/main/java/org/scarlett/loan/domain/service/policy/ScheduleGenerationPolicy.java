package org.scarlett.loan.domain.service.policy;

import org.scarlett.loan.domain.model.Loan;

public class ScheduleGenerationPolicy implements Policy<Loan> {
    public static ScheduleGenerationPolicy getInstance() {
        return null;
    }

    @Override
    public void apply(Loan obj) {

    }
}
