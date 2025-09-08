package com.bajajbroking.sdk.http.exceptions;

/**
 * An unclassified, general error. Default code is 404
 */
public class NotFoundException extends BajajBrokingException {
    // initialize and call the base class
    public NotFoundException(String message, int code){
        super(message, code);
    }
}
