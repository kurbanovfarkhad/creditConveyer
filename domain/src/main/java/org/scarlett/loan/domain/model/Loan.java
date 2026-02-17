package org.scarlett.loan.domain.model;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.scarlett.loan.domain.model.state.LoanState;
import org.scarlett.loan.domain.model.state.impl.CreatedLoanStateImpl;
import org.scarlett.loan.domain.service.policy.Policy;
import org.scarlett.loan.domain.vo.*;

import java.util.List;

//только то что связано с лоан сущностью у нас тут в агрегате
//основная идея агрегата бытьсвязующем звеном между внешкой и композиционными сущностями
@Setter(AccessLevel.PRIVATE)
@Getter
public class Loan implements LoanView {
    private LoanId id;
    private List<Installment> installments;
    private LoanProductId loanProductId;
    private List<AppliedPayment> payments;
    private Money principalOutstanding; // основной долг
    private Money originalPrincipal; // основной долг
    private Money interestOutstanding;
    private Money penaltyOutstanding;
    private LoanState state = new CreatedLoanStateImpl();
    private Integer term;

    static Loan createLoan(LoanProduct product, Money principal, Integer term, List<Policy<Loan>> policies) {
        Loan loan = new Loan();
        loan.setTerm(term);
        loan.setLoanProductId(product.getLoanProductId());
        loan.setOriginalPrincipal(principal);
        policies.forEach(el -> {
            el.apply(loan);
            // generateSchedule
            // calculate outstanding
            // run statemachine??
        });
        return loan;
    }

    public List<Installment> getInstallments() {
        return this.installments.stream().toList();
    }

    public AppliedPayment applyPayment(PaymentId paymentId, PaymentDate paymentDate, Money amount, List<Policy> policies) {
        //something
        //просто добавляет оплату без расчетов
        //расчеты проиходят в полиси
        policies.forEach(el -> {
            el.apply(this);
        });
        return null;
    }

    public boolean hasOverdue() {
        //найти текущий инстолмент и проверить не просрочен ли он
        return false;
    }
}
