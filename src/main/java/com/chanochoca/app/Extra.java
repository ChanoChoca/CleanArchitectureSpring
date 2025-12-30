package com.chanochoca.app;

import java.math.BigDecimal;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import com.chanochoca.app.adapter.out.persistence.AccountEntity;
import com.chanochoca.app.adapter.out.persistence.SpringAccountRepository;

@Component
public class Extra implements InitializingBean {
    private final SpringAccountRepository extra;

    public Extra(SpringAccountRepository extra) {
        this.extra = extra;
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        this.extra.save(new AccountEntity(null, BigDecimal.valueOf(20)));
        this.extra.save(new AccountEntity(null, BigDecimal.valueOf(25)));
    }
}
