package com.levelup.level_up_backend.exception;

public class EmailAlreadyExistsException extends RuntimeException{
    public  EmailAlreadyExistsException(String message){
        super(message);
    }
}
