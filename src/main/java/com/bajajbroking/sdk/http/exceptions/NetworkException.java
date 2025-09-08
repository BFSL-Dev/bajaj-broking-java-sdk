package com.bajajbroking.sdk.http.exceptions;

/**
 * Represents a network issue between Bajaj and the backend Order Management System (OMS).
 * Default code is 503.
 */

public class NetworkException extends BajajBrokingException {

    // initialize Bajaj Network exception and call Base Exception constructor
    public NetworkException(String message, int code){
        super(message, code);
    }
}
