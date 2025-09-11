package com.vnu.trak_in.exception;

public class NotEnoughLeaveBalanceException extends DomainException {
    public NotEnoughLeaveBalanceException(String message) {
        super(message);
    }
}
