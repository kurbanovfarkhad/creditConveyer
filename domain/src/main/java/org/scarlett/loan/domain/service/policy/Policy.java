package org.scarlett.loan.domain.service.policy;

public interface Policy<T> {
    void apply(T obj);
}
