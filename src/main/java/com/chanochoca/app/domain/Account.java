package com.chanochoca.app.domain;

import java.math.BigDecimal;

public class Account {
    private Long id;
    private BigDecimal amount;

    public Account(Long id, BigDecimal amount) {
        this.id = id;
        this.amount = amount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Boolean isBalanceGreaterThan(BigDecimal anotherAmount) {
        return this.amount.compareTo(anotherAmount) >= 0;
    }

    public void plus(BigDecimal amount) {
        this.amount = this.amount.add(amount);
    }

    public void substract(BigDecimal amount) {
        this.amount = this.amount.subtract(amount);
    }
}
