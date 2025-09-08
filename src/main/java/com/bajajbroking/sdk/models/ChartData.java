package com.bajajbroking.sdk.models;

import com.google.gson.annotations.SerializedName;

import java.util.List;

/**
 * Model representing the response for charts historical candle data from Bajaj Broking Open API.
 */
public class ChartData {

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
     * Start date for chart data.
     */
    @SerializedName("fromDate")
    private String fromDate;

    /**
     * End date for chart data.
     */
    @SerializedName("toDate")
    private String toDate;

    /**
     * Chart interval (e.g., 1, 5, 15, D, W, M).
     */
    @SerializedName("interval")
    private String interval;

    /**
     * Chart candle data represented as list of string arrays.
     * Each string contains: Date, Open, High, Low, Close, OI, Volume.
     */
    @SerializedName("chartData")
    private List<String> chartData;

    /**
     * Retrieves the exchange ID.
     *
     * @return Exchange ID.
     */
    public Integer getExchId() {
        return exchId;
    }

    /**
     * Sets the exchange ID.
     *
     * @param exchId Exchange ID.
     */
    public void setExchId(Integer exchId) {
        this.exchId = exchId;
    }

    /**
     * Retrieves the token symbol.
     *
     * @return Token symbol.
     */
    public Integer getTokenSymbol() {
        return tokenSymbol;
    }

    /**
     * Sets the token symbol.
     *
     * @param tokenSymbol Token symbol.
     */
    public void setTokenSymbol(Integer tokenSymbol) {
        this.tokenSymbol = tokenSymbol;
    }

    /**
     * Retrieves the start date for chart data.
     *
     * @return From date.
     */
    public String getFromDate() {
        return fromDate;
    }

    /**
     * Sets the start date for chart data.
     *
     * @param fromDate From date.
     */
    public void setFromDate(String fromDate) {
        this.fromDate = fromDate;
    }

    /**
     * Retrieves the end date for chart data.
     *
     * @return To date.
     */
    public String getToDate() {
        return toDate;
    }

    /**
     * Sets the end date for chart data.
     *
     * @param toDate To date.
     */
    public void setToDate(String toDate) {
        this.toDate = toDate;
    }

    /**
     * Retrieves the chart interval.
     *
     * @return Chart interval.
     */
    public String getInterval() {
        return interval;
    }

    /**
     * Sets the chart interval.
     *
     * @param interval Chart interval.
     */
    public void setInterval(String interval) {
        this.interval = interval;
    }

    /**
     * Retrieves the list of chart data candles.
     * Each string represents a candle in format: Date, Open, High, Low, Close, OI, Volume.
     *
     * @return List of chart data strings.
     */
    public List<String> getChartData() {
        return chartData;
    }

    /**
     * Sets the chart data candles.
     * Each string represents a candle in format: Date, Open, High, Low, Close, OI, Volume.
     *
     * @param chartData List of chart data strings.
     */
    public void setChartData(List<String> chartData) {
        this.chartData = chartData;
    }
}

