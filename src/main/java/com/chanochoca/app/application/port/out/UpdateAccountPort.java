package com.chanochoca.app.application.port.out;

import com.chanochoca.app.domain.Account;

public interface UpdateAccountPort {
    void update(Account account);
}
