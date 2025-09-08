package com.bajajbroking.sdk.models;

import com.google.gson.annotations.SerializedName;

/**
 * Model representing the request payload for fetching chart or historical candle data.
 */
public class ChartRequest {

    /**
     * Exchange ID (exchange code numeric representation).
     */
    @SerializedName("exchId")
    private Integer exchId;

    /**
     * Token or symbol code for the instrument.
     */
    @SerializedName("token_symbol")
    private Integer tokenSymbol;

    /**
     * Start date for fetching chart data (format: yyyy-MM-dd).
     */
    @SerializedName("fromDate")
    private String fromDate;

    /**
     * End date for fetching chart data (format: yyyy-MM-dd).
     */
    @SerializedName("toDate")
    private String toDate;

    /**
     * Chart interval (candle size or bar size in minutes).
     */
    @SerializedName("interval")
    private String interval;

    /**
     * Retrieves the exchange ID.
     * @return Exchange ID.
     */
    public Integer getExchId() {
        return exchId;
    }

    /**
     * Sets the exchange ID.
     * @param exchId Exchange ID.
     */
    public void setExchId(Integer exchId) {
        this.exchId = exchId;
    }

    /**
     * Retrieves the token or symbol code.
     * @return Token symbol.
     */
    public Integer getTokenSymbol() {
        return tokenSymbol;
    }

    /**
     * Sets the token or symbol code.
     * @param tokenSymbol Token symbol.
     */
    public void setTokenSymbol(Integer tokenSymbol) {
        this.tokenSymbol = tokenSymbol;
    }

    /**
     * Retrieves the start date for fetching chart data.
     * @return From date in yyyy-MM-dd format.
     */
    public String getFromDate() {
        return fromDate;
    }

    /**
     * Sets the start date for fetching chart data.
     * @param fromDate From date in yyyy-MM-dd format.
     */
    public void setFromDate(String fromDate) {
        this.fromDate = fromDate;
    }

    /**
     * Retrieves the end date for fetching chart data.
     * @return To date in yyyy-MM-dd format.
     */
    public String getToDate() {
        return toDate;
    }

    /**
     * Sets the end date for fetching chart data.
     * @param toDate To date in yyyy-MM-dd format.
     */
    public void setToDate(String toDate) {
        this.toDate = toDate;
    }

    /**
     * Retrieves the chart interval.
     * @return Interval
     * MINUTES: "1", "2", "5", "10", "15", "30", "60", "120", "180", "240"
     * Long term: D, W, M, Q, H, Y
     * D = DAY
     * W = WEEK
     * M= MONTH
     * Q = QUATERLY
     * H = HALF YEARLY
     * Y = YEARLY
     */
    public String getInterval() {
        return interval;
    }

    /**
     * Sets the chart interval.
     * @param interval Interval
     * MINUTES: "1", "2", "5", "10", "15", "30", "60", "120", "180", "240"
     * Long term: D, W, M, Q, H, Y
     * D = DAY
     * W = WEEK
     * M= MONTH
     * Q = QUATERLY
     * H = HALF YEARLY
     * Y = YEARLY
     */
    public void setInterval(String interval) {
        this.interval = interval;
    }
}
