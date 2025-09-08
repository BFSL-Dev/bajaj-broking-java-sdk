package com.bajajbroking.sdk.stream.models;
/**
 * Represents index market data record received from the Bajaj Broking stream.
 */
public class IndexRecord implements StreamRecord {

    /**
     * Last traded price.
     */
    private double LTP;

    /**
     * Previous day close price.
     */
    private double PrevDayClose;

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
     * Gets the last traded price.
     * @return LTP
     */
    public double getLTP() {
        return LTP;
    }

    /**
     * Gets the previous day close price.
     * @return previous close
     */
    public double getPrevDayClose() {
        return PrevDayClose;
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
