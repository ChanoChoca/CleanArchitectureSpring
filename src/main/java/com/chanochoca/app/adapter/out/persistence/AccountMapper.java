package com.chanochoca.app.adapter.out.persistence;

import com.chanochoca.app.domain.Account;

public class AccountMapper {
    public static Account entityToDomain(AccountEntity entity) {
        return new Account(entity.getId(), entity.getAmount());
    }

    public static AccountEntity domainToEntity(Account account) {
        return new AccountEntity(account.getId(), account.getAmount());
    }
}