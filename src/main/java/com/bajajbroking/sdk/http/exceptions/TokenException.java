package com.bajajbroking.sdk.http.exceptions;

/**
 * Denotes session is expired.
 */
public class TokenException extends BajajBrokingException {
    public TokenException(String message, int code) {
        super(message, code);
    }
}
