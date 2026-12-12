package com.levelup.level_up_backend.exception;

public class InvalidQuestStatusException extends RuntimeException {
    public InvalidQuestStatusException(String message) {
        super(message);
    }
}
