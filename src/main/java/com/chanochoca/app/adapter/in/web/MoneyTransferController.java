package com.chanochoca.app.adapter.in.web;

import org.springframework.web.bind.annotation.RestController;

import com.chanochoca.app.application.port.in.SendMoneyCommand;
import com.chanochoca.app.application.port.in.SendMoneyPort;
import com.chanochoca.app.common.WebAdapter;

import java.math.BigDecimal;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


@WebAdapter
@RestController
public class MoneyTransferController {
    private final SendMoneyPort sendMoneyPort;

    public MoneyTransferController(SendMoneyPort sendMoneyPort) {
        this.sendMoneyPort = sendMoneyPort;
    }

    @PostMapping(path = "/accounts/transfer/{sourceAccountId}/{targetAccountId}/{amount}")
    void transfer(
        @PathVariable("sourceAccountId") Long sourceAccountId,
        @PathVariable("targetAccountId") Long targetAccountId,
        @PathVariable("amount") BigDecimal amount
    ) {
        SendMoneyCommand command = new SendMoneyCommand(
            sourceAccountId,
            targetAccountId,
            amount
        );

        sendMoneyPort.send(command);
    }
}
