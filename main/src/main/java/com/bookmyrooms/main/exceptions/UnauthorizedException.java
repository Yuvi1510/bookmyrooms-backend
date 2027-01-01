package com.bookmyrooms.main.exceptions;

public class UnauthorizedException extends RuntimeException{
    public UnauthorizedException(){
        super("Unauthorized!");
    }
}
