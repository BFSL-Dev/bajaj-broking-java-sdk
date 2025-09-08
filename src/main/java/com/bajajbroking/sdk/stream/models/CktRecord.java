package com.bajajbroking.sdk.stream.models;

/**
 * Represents circuit limit data record received from the Bajaj Broking stream.
 */
public class CktRecord implements StreamRecord {

    /**
     * Lower Circuit Limit.
     */
    private double LCL;

    /**
     * Upper Circuit Limit.
     */
    private double UCL;

    /**
     * Exchange ID (e.g., NSE).
     */
    private String ExchId;

    /**
     * Token of the instrument.
     */
    private int Token;

    /**
     * Time the record was generated.
     */
    private String RecordTime;

    /**
     * Type of the record.
     */
    private String RecordType;

    /**
     * Gets the lower circuit limit.
     * @return lower circuit limit
     */
    public double getLCL() {
        return LCL;
    }

    /**
     * Gets the upper circuit limit.
     * @return upper circuit limit
     */
    public double getUCL() {
        return UCL;
    }

    /**
     * Gets the exchange ID.
     * @return exchange ID
     */
    public String getExchId() {
        return ExchId;
    }

    /**
     * Gets the token.
     * @return token
     */
    public int getToken() {
        return Token;
    }

    /**
     * Gets the record generation time.
     * @return record time
     */
    public String getRecordTime() {
        return RecordTime;
    }

    /**
     * Gets the record type.
     * @return record type
     */
    @Override
    public String getRecordType() {
        return RecordType;
    }
}
