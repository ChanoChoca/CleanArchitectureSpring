package com.chanochoca.app.application.port.out;

import com.chanochoca.app.domain.Account;

public interface LoadAccountPort {
    Account load(Long id);
}
