package com.bajajbroking.sdk.http.exceptions;

/**
 * Represents permission denied exceptions for certain calls.
 * Default code is 403
 */
public class PermissionException extends BajajBrokingException {
    public PermissionException(String message, int code){
        super(message, code);
    }
}
