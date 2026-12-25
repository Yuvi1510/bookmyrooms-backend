package com.bookmyrooms.main.exceptions;

public class NotAHostException extends RuntimeException{

    public NotAHostException(){
        super("You are not a host");
    }
}
