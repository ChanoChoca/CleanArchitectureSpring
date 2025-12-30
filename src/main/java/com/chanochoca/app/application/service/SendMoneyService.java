package com.chanochoca.app.application.service;

import org.springframework.transaction.annotation.Transactional;

import com.chanochoca.app.application.port.in.SendMoneyCommand;
import com.chanochoca.app.application.port.in.SendMoneyPort;
import com.chanochoca.app.application.port.out.LoadAccountPort;
import com.chanochoca.app.application.port.out.UpdateAccountPort;
import com.chanochoca.app.common.UseCase;
import com.chanochoca.app.domain.Account;

@UseCase
public class SendMoneyService implements SendMoneyPort {
    private final LoadAccountPort loadAccountPort;
    private final UpdateAccountPort updateAccountPort;

    public SendMoneyService(LoadAccountPort loadAccountPort, UpdateAccountPort updateAccountPort) {
        this.loadAccountPort = loadAccountPort;
        this.updateAccountPort = updateAccountPort;
    }

    @Transactional
    @Override
    public boolean send(SendMoneyCommand command) {
        Account source = loadAccountPort.load(command.getSourceId());
        Account target = loadAccountPort.load(command.getTargetId());

        if (!source.isBalanceGreaterThan(command.getAmount())) {
            throw new RuntimeException("Source account not have enoguh balance account ... ");
        }

        target.plus(command.getAmount());
        source.substract(command.getAmount());

        updateAccountPort.update(source);
        updateAccountPort.update(target);

        return true;
    }
}
