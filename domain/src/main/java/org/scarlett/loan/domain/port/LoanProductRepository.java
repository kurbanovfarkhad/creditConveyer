package org.scarlett.loan.domain.port;

import org.scarlett.loan.domain.model.LoanProduct;
import org.scarlett.loan.domain.vo.LoanProductId;

import java.util.Optional;

public class LoanProductRepository {
    public Optional<LoanProduct> findById(LoanProductId productId) {
        return null;
    }
}
