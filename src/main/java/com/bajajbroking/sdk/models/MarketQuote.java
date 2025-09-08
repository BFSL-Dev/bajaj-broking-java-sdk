package com.bajajbroking.sdk.models;

import com.google.gson.annotations.SerializedName;

/**
 * Represents a market quote for a specific instrument.
 */
public class MarketQuote {

    /**
     * Exchange-specific symbol data including OHLC and Depth.
     */
    @SerializedName("ExchSymbol")
    private ExchangeSymbol exchSymbol;

    /**
     * Last updated timestamp for this quote (epoch time).
     */
    @SerializedName("timestamp")
    private long timestamp;

    /**
     * Instrument ISIN code (International Securities Identification Number).
     */
    @SerializedName("instrument_isin")
    private String instrumentIsin;

    /**
     * Instrument token ID.
     */
    @SerializedName("token")
    private int token;

    /**
     * Trading symbol of the instrument.
     */
    @SerializedName("symbol")
    private String symbol;

    /**
     * Last traded price.
     */
    @SerializedName("last_price")
    private double lastPrice;

    /**
     * Total traded volume.
     */
    @SerializedName("volume")
    private int volume;

    /**
     * Average traded price.
     */
    @SerializedName("average_price")
    private double averagePrice;

    /**
     * Open Interest.
     */
    @SerializedName("oi")
    private int oi;

    /**
     * Net change in price compared to previous close.
     */
    @SerializedName("net_change")
    private double netChange;

    /**
     * Total buy quantity in market depth.
     */
    @SerializedName("total_buy_quantity")
    private int totalBuyQuantity;

    /**
     * Total sell quantity in market depth.
     */
    @SerializedName("total_sell_quantity")
    private int totalSellQuantity;

    /**
     * Lower circuit limit price.
     */
    @SerializedName("lower_circuit_limit")
    private double lowerCircuitLimit;

    /**
     * Upper circuit limit price.
     */
    @SerializedName("upper_circuit_limit")
    private double upperCircuitLimit;

    /**
     * Last trade timestamp (epoch time).
     */
    @SerializedName("last_trade_time")
    private long lastTradeTime;

    /**
     * Open Interest day high.
     */
    @SerializedName("oi_day_high")
    private int oiDayHigh;

    /**
     * Open Interest day low.
     */
    @SerializedName("oi_day_low")
    private int oiDayLow;

    // ---------------- GETTERS AND SETTERS WITH JAVADOCS ----------------

    /**
     * Gets exchange symbol data.
     * @return ExchangeSymbol object
     */
    public ExchangeSymbol getExchSymbol() {
        return exchSymbol;
    }

    /**
     * Sets exchange symbol data.
     * @param exchSymbol ExchangeSymbol object
     */
    public void setExchSymbol(ExchangeSymbol exchSymbol) {
        this.exchSymbol = exchSymbol;
    }

    /**
     * Gets the timestamp of this quote.
     * @return timestamp (epoch)
     */
    public long getTimestamp() {
        return timestamp;
    }

    /**
     * Sets the timestamp of this quote.
     * @param timestamp epoch time
     */
    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    /**
     * Gets instrument ISIN.
     * @return ISIN code
     */
    public String getInstrumentIsin() {
        return instrumentIsin;
    }

    /**
     * Sets instrument ISIN.
     * @param instrumentIsin ISIN code
     */
    public void setInstrumentIsin(String instrumentIsin) {
        this.instrumentIsin = instrumentIsin;
    }

    /**
     * Gets instrument token.
     * @return token ID
     */
    public int getToken() {
        return token;
    }

    /**
     * Sets instrument token.
     * @param token token ID
     */
    public void setToken(int token) {
        this.token = token;
    }

    /**
     * Gets trading symbol.
     * @return trading symbol
     */
    public String getSymbol() {
        return symbol;
    }

    /**
     * Sets trading symbol.
     * @param symbol trading symbol
     */
    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    /**
     * Gets last traded price.
     * @return last price
     */
    public double getLastPrice() {
        return lastPrice;
    }

    /**
     * Sets last traded price.
     * @param lastPrice last price
     */
    public void setLastPrice(double lastPrice) {
        this.lastPrice = lastPrice;
    }

    /**
     * Gets total traded volume.
     * @return volume
     */
    public int getVolume() {
        return volume;
    }

    /**
     * Sets total traded volume.
     * @param volume total volume
     */
    public void setVolume(int volume) {
        this.volume = volume;
    }

    /**
     * Gets average traded price.
     * @return average price
     */
    public double getAveragePrice() {
        return averagePrice;
    }

    /**
     * Sets average traded price.
     * @param averagePrice average price
     */
    public void setAveragePrice(double averagePrice) {
        this.averagePrice = averagePrice;
    }

    /**
     * Gets open interest.
     * @return OI
     */
    public int getOi() {
        return oi;
    }

    /**
     * Sets open interest.
     * @param oi open interest
     */
    public void setOi(int oi) {
        this.oi = oi;
    }

    /**
     * Gets net change in price.
     * @return net change
     */
    public double getNetChange() {
        return netChange;
    }

    /**
     * Sets net change in price.
     * @param netChange net change
     */
    public void setNetChange(double netChange) {
        this.netChange = netChange;
    }

    /**
     * Gets total buy quantity.
     * @return buy quantity
     */
    public int getTotalBuyQuantity() {
        return totalBuyQuantity;
    }

    /**
     * Sets total buy quantity.
     * @param totalBuyQuantity buy quantity
     */
    public void setTotalBuyQuantity(int totalBuyQuantity) {
        this.totalBuyQuantity = totalBuyQuantity;
    }

    /**
     * Gets total sell quantity.
     * @return sell quantity
     */
    public int getTotalSellQuantity() {
        return totalSellQuantity;
    }

    /**
     * Sets total sell quantity.
     * @param totalSellQuantity sell quantity
     */
    public void setTotalSellQuantity(int totalSellQuantity) {
        this.totalSellQuantity = totalSellQuantity;
    }

    /**
     * Gets lower circuit limit.
     * @return lower circuit price
     */
    public double getLowerCircuitLimit() {
        return lowerCircuitLimit;
    }

    /**
     * Sets lower circuit limit.
     * @param lowerCircuitLimit lower circuit price
     */
    public void setLowerCircuitLimit(double lowerCircuitLimit) {
        this.lowerCircuitLimit = lowerCircuitLimit;
    }

    /**
     * Gets upper circuit limit.
     * @return upper circuit price
     */
    public double getUpperCircuitLimit() {
        return upperCircuitLimit;
    }

    /**
     * Sets upper circuit limit.
     * @param upperCircuitLimit upper circuit price
     */
    public void setUpperCircuitLimit(double upperCircuitLimit) {
        this.upperCircuitLimit = upperCircuitLimit;
    }

    /**
     * Gets last trade timestamp.
     * @return last trade time
     */
    public long getLastTradeTime() {
        return lastTradeTime;
    }

    /**
     * Sets last trade timestamp.
     * @param lastTradeTime last trade time
     */
    public void setLastTradeTime(long lastTradeTime) {
        this.lastTradeTime = lastTradeTime;
    }

    /**
     * Gets open interest day high.
     * @return OI day high
     */
    public int getOiDayHigh() {
        return oiDayHigh;
    }

    /**
     * Sets open interest day high.
     * @param oiDayHigh OI day high
     */
    public void setOiDayHigh(int oiDayHigh) {
        this.oiDayHigh = oiDayHigh;
    }

    /**
     * Gets open interest day low.
     * @return OI day low
     */
    public int getOiDayLow() {
        return oiDayLow;
    }

    /**
     * Sets open interest day low.
     * @param oiDayLow OI day low
     */
    public void setOiDayLow(int oiDayLow) {
        this.oiDayLow = oiDayLow;
    }
}

