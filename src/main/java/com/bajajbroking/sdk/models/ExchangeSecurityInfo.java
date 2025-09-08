package com.bajajbroking.sdk.models;

import com.google.gson.annotations.SerializedName;

/**
 * Represents exchange-specific security price information.
 */
public class ExchangeSecurityInfo {

    /** Last traded price. */
    @SerializedName("ltp")
    private double ltp;

    /** Trading series (e.g., EQ, A, B). */
    @SerializedName("series")
    private String series;

    /** Tick size (minimum price increment). */
    @SerializedName("ticksize")
    private double tickSize;

    /** Previous close price. */
    @SerializedName("prevClose")
    private double previousClose;

    /**
     * Gets the last traded price.
     * @return Last traded price.
     */
    public double getLtp() {
        return ltp;
    }

    /**
     * Sets the last traded price.
     * @param ltp Last traded price.
     */
    public void setLtp(double ltp) {
        this.ltp = ltp;
    }

    /**
     * Gets the trading series.
     * @return Trading series.
     */
    public String getSeries() {
        return series;
    }

    /**
     * Sets the trading series.
     * @param series Trading series.
     */
    public void setSeries(String series) {
        this.series = series;
    }

    /**
     * Gets the tick size.
     * @return Tick size.
     */
    public double getTickSize() {
        return tickSize;
    }

    /**
     * Sets the tick size.
     * @param tickSize Tick size.
     */
    public void setTickSize(double tickSize) {
        this.tickSize = tickSize;
    }

    /**
     * Gets the previous close price.
     * @return Previous close price.
     */
    public double getPreviousClose() {
        return previousClose;
    }

    /**
     * Sets the previous close price.
     * @param previousClose Previous close price.
     */
    public void setPreviousClose(double previousClose) {
        this.previousClose = previousClose;
    }
}
