package com.chanochoca.app.application.port.in;

public interface SendMoneyPort {
    public boolean send(SendMoneyCommand command);
}
