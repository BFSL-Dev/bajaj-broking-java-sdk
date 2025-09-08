package com.bajajbroking.sdk.http.exceptions;

/**
 * An unclassified, general error. Default code is 429
 */
public class RateLimitException extends BajajBrokingException {
    // initialize and call the base class
    public RateLimitException(String message, int code){
        super(message, code);
    }
}
