package com.bajajbroking.sdk.http.exceptions;

/**
 * This is the base exception class which has a publicly accessible message and code that
 * is received from Bajaj Connect api.
 */

public class BajajBrokingException extends Throwable {

    // variables
    public String message;
    public int code;

    // constructor that sets the message
    public BajajBrokingException(String message){
        this.message = message;
    }

    // constructor that sets the message and code
    public BajajBrokingException(String message, int code){
        this.message = message;
        this.code = code;
    }
}
