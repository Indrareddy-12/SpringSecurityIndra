package com.example.SecurityProjectIndra.exception;

public class MalformedJwtException extends RuntimeException{
    public MalformedJwtException(String message) {
        super(message);
    }
}
