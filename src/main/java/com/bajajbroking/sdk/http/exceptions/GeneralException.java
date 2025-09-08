package com.bajajbroking.sdk.http.exceptions;

/**
 * An unclassified, general error. Default code is 500
 */
public class GeneralException extends BajajBrokingException {
    // initialize and call the base class
    public GeneralException(String message, int code){
        super(message, code);
    }
}
