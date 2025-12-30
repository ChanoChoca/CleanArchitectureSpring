package com.chanochoca.app.adapter.out.persistence;

import com.chanochoca.app.application.port.out.LoadAccountPort;
import com.chanochoca.app.application.port.out.UpdateAccountPort;
import com.chanochoca.app.common.PersistenceAdapter;
import com.chanochoca.app.domain.Account;

@PersistenceAdapter
public class AccountPersistenceAdapter implements LoadAccountPort, UpdateAccountPort {
    private final SpringAccountRepository repository;

    public AccountPersistenceAdapter(SpringAccountRepository repository) {
        this.repository = repository;
    }

    @Override
    public Account load(Long id) {
        return repository.findById(id)
            .map(AccountMapper::entityToDomain)
            .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    @Override
    public void update(Account account) {
        repository.save(AccountMapper.domainToEntity(account));
    }
}