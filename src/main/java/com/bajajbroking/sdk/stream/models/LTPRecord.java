package com.bajajbroking.sdk.stream.models;

/**
 * Represents the real-time Last Traded Price (LTP) record received from the Bajaj Broking streaming feed.
 */
public class LTPRecord implements StreamRecord {

    /**
     * Last Traded Price of the instrument.
     */
    private double LTP;

    /**
     * Last Traded Quantity.
     */
    private double LTQ;

    /**
     * Average Traded Price.
     */
    private double ATP;

    /**
     * Total traded volume.
     */
    private double Volume;

    /**
     * Open Interest.
     */
    private double OI;

    /**
     * Exchange ID (e.g., NSE, BSE).
     */
    private String ExchId;

    /**
     * Unique token representing the instrument.
     */
    private int Token;

    /**
     * Timestamp when the record was generated.
     */
    private String RecordTime;

    /**
     * Record type identifier (should be "LTP" for this class).
     */
    private String RecordType;

    /**
     * Gets the last traded price.
     * @return last traded price
     */
    public double getLTP() {
        return LTP;
    }

    /**
     * Gets the last traded quantity.
     * @return last traded quantity
     */
    public double getLTQ() {
        return LTQ;
    }

    /**
     * Gets the average traded price.
     * @return average traded price
     */
    public double getATP() {
        return ATP;
    }

    /**
     * Gets the total traded volume.
     * @return traded volume
     */
    public double getVolume() {
        return Volume;
    }

    /**
     * Gets the open interest.
     * @return open interest
     */
    public double getOI() {
        return OI;
    }

    /**
     * Gets the exchange ID.
     * @return exchange ID
     */
    public String getExchId() {
        return ExchId;
    }

    /**
     * Gets the instrument token.
     * @return token
     */
    public int getToken() {
        return Token;
    }

    /**
     * Gets the time when this record was captured.
     * @return record timestamp
     */
    public String getRecordTime() {
        return RecordTime;
    }

    /**
     * Gets the record type ("LTP").
     * @return record type
     */
    @Override
    public String getRecordType() {
        return RecordType;
    }
}
