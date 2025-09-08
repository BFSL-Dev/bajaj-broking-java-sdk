package com.bajajbroking.sdk.models;

/**
 * Represents a key-value pair parameter used in the EDIS redirection request.
 */
public class EDISRedirectParam {

    /**
     * Parameter key (e.g., msg, ReferenceNumber).
     */
    private String key;

    /**
     * Parameter value (base64 encoded or encrypted).
     */
    private String value;

    /**
     * Gets the parameter key.
     * @return parameter key
     */
    public String getKey() {
        return key;
    }

    /**
     * Sets the parameter key.
     * @param key parameter key
     */
    public void setKey(String key) {
        this.key = key;
    }

    /**
     * Gets the parameter value.
     * @return parameter value
     */
    public String getValue() {
        return value;
    }

    /**
     * Sets the parameter value.
     * @param value parameter value
     */
    public void setValue(String value) {
        this.value = value;
    }
}
