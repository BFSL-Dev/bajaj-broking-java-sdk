package com.bajajbroking.sdk.stream.models;

/**
 * Represents the OHLC (Open, High, Low, Close) candle record received from the Bajaj Broking streaming feed.
 */
public class OHLCRecord implements StreamRecord {

    /**
     * Opening price of the instrument.
     */
    private double Open;

    /**
     * Highest price traded during the period.
     */
    private double High;

    /**
     * Lowest price traded during the period.
     */
    private double Low;

    /**
     * Closing price of the instrument.
     */
    private double Close;

    /**
     * Previous day's closing price.
     */
    private double PrevDayClose;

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
     * Record type identifier (should be "OHLC" for this class).
     */
    private String RecordType;

    /**
     * Gets the opening price.
     * @return open price
     */
    public double getOpen() {
        return Open;
    }

    /**
     * Gets the highest price traded during the period.
     * @return high price
     */
    public double getHigh() {
        return High;
    }

    /**
     * Gets the lowest price traded during the period.
     * @return low price
     */
    public double getLow() {
        return Low;
    }

    /**
     * Gets the closing price.
     * @return close price
     */
    public double getClose() {
        return Close;
    }

    /**
     * Gets the previous day's closing price.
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
     * Gets the record type ("OHLC").
     * @return record type
     */
    @Override
    public String getRecordType() {
        return RecordType;
    }
}
