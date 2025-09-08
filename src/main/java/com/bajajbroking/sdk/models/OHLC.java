package com.bajajbroking.sdk.models;

import com.google.gson.annotations.SerializedName;

/**
 * OHLC (Open, High, Low, Close) candle structure.
 */
public class OHLC {

    /**
     * Open price.
     */
    @SerializedName("open")
    private double open;

    /**
     * High price.
     */
    @SerializedName("high")
    private double high;

    /**
     * Low price.
     */
    @SerializedName("low")
    private double low;

    /**
     * Close price.
     */
    @SerializedName("close")
    private double close;

    /**
     * Gets open price.
     * @return open price.
     */
    public double getOpen() {
        return open;
    }

    /**
     * Sets open price.
     * @param open open price.
     */
    public void setOpen(double open) {
        this.open = open;
    }

    /**
     * Gets high price.
     * @return high price.
     */
    public double getHigh() {
        return high;
    }

    /**
     * Sets high price.
     * @param high high price.
     */
    public void setHigh(double high) {
        this.high = high;
    }

    /**
     * Gets low price.
     * @return low price.
     */
    public double getLow() {
        return low;
    }

    /**
     * Sets low price.
     * @param low low price.
     */
    public void setLow(double low) {
        this.low = low;
    }

    /**
     * Gets close price.
     * @return close price.
     */
    public double getClose() {
        return close;
    }

    /**
     * Sets close price.
     * @param close close price.
     */
    public void setClose(double close) {
        this.close = close;
    }
}

