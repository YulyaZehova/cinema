package org.academy.exception;

import org.academy.entity.enums.ErrorCode;

public class EmailException extends RuntimeException {

    public EmailException(String message) {
        super(message);
    }

    public EmailException(String message,
            ErrorCode code) {
        super(message);
    }
}