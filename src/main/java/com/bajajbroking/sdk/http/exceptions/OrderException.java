package com.bajajbroking.sdk.http.exceptions;

/**
 * Represents all order placement and manipulation errors.
 * Default code is 500.
 */

public class OrderException extends BajajBrokingException {

    // initialize Order Exception and call base exception constructor
    public OrderException(String message, int code){
        super(message, code);
    }
}
