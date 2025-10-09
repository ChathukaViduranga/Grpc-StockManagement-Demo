package com.vinsguru.user.exceptions;

public class InsufficiantBalanceException extends RuntimeException{
    private static final String MESSAGE = "user [id = %id] does not have enough balance to complete the transaaction";
    public InsufficiantBalanceException(Integer userId){
        super(MESSAGE.formatted(userId));
    }
}
