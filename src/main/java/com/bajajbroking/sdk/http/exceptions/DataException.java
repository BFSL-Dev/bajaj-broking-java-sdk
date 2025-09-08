package com.bajajbroking.sdk.http.exceptions;

/**
 * Exceptions raised when invalid data is returned from bajaj trade.
 */

public class DataException extends BajajBrokingException {

    // initialize 2fa exception and call constructor of Base Exception
    public DataException(String message, int code){
        super(message, code);
    }
}

