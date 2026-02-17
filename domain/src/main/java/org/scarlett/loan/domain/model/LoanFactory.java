package org.scarlett.loan.domain.model;

import org.scarlett.loan.domain.port.LoanProductRepository;
import org.scarlett.loan.domain.service.policy.ScheduleGenerationPolicy;
import org.scarlett.loan.domain.vo.LoanProductId;
import org.scarlett.loan.domain.vo.Money;

import java.util.List;

public class LoanFactory {
    private LoanProductRepository productRepository;

    public Loan createLoan(LoanProductId productId, Money principal, int term) {
        LoanProduct product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + productId));
        return Loan.createLoan(product, principal, term, List.of(ScheduleGenerationPolicy.getInstance()));
    }
}
