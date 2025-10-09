package com.vinsguru.user.exceptions;

public class InsufficientSharesException extends RuntimeException{
    private static final String MESSAGE = "user [id = %d] does not have enough shares to complete the transaaction";
    public InsufficientSharesException(Integer userId){
        super(MESSAGE.formatted(userId));
    }
}
