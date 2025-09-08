package com.bajajbroking.sdk.models;

import com.google.gson.annotations.SerializedName;

/**
 * Represents an individual symbol's market data in a watchlist.
 */
public class WatchlistData {

    @SerializedName("avgTradePrice")
    private double avgTradePrice;

    @SerializedName("closePrice")
    private double closePrice;

    @SerializedName("exchange")
    private int exchange;

    @SerializedName("expiry")
    private long expiry;

    @SerializedName("fullName")
    private String fullName;

    @SerializedName("highPrice")
    private double highPrice;

    @SerializedName("instType")
    private String instType;

    @SerializedName("isin")
    private String isin;

    @SerializedName("lastTradedTime")
    private long lastTradedTime;

    @SerializedName("lastUpdatedTime")
    private long lastUpdatedTime;

    @SerializedName("lowPrice")
    private double lowPrice;

    @SerializedName("ltp")
    private double ltp;

    @SerializedName("mktLot")
    private int mktLot;

    @SerializedName("msilToken")
    private int msilToken;

    @SerializedName("openPrice")
    private double openPrice;

    @SerializedName("ord")
    private int ord;

    @SerializedName("prevClose")
    private double prevClose;

    @SerializedName("series")
    private String series;

    @SerializedName("strikePrice")
    private double strikePrice;

    @SerializedName("symbol")
    private String symbol;

    @SerializedName("ticksize")
    private double ticksize;

    @SerializedName("token")
    private int token;

    @SerializedName("volume")
    private int volume;

    @SerializedName("xExchToken")
    private int xExchToken;

    /** @return Average traded price */
    public double getAvgTradePrice() {
        return avgTradePrice;
    }

    /** @param avgTradePrice Average traded price */
    public void setAvgTradePrice(double avgTradePrice) {
        this.avgTradePrice = avgTradePrice;
    }

    /** @return Close price */
    public double getClosePrice() {
        return closePrice;
    }

    /** @param closePrice Close price */
    public void setClosePrice(double closePrice) {
        this.closePrice = closePrice;
    }

    /** @return Exchange ID */
    public int getExchange() {
        return exchange;
    }

    /** @param exchange Exchange ID */
    public void setExchange(int exchange) {
        this.exchange = exchange;
    }

    /** @return Expiry timestamp */
    public long getExpiry() {
        return expiry;
    }

    /** @param expiry Expiry timestamp */
    public void setExpiry(long expiry) {
        this.expiry = expiry;
    }

    /** @return Full name of the instrument */
    public String getFullName() {
        return fullName;
    }

    /** @param fullName Full name of the instrument */
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    /** @return High price */
    public double getHighPrice() {
        return highPrice;
    }

    /** @param highPrice High price */
    public void setHighPrice(double highPrice) {
        this.highPrice = highPrice;
    }

    /** @return Instrument type */
    public String getInstType() {
        return instType;
    }

    /** @param instType Instrument type */
    public void setInstType(String instType) {
        this.instType = instType;
    }

    /** @return ISIN code */
    public String getIsin() {
        return isin;
    }

    /** @param isin ISIN code */
    public void setIsin(String isin) {
        this.isin = isin;
    }

    /** @return Last traded time */
    public long getLastTradedTime() {
        return lastTradedTime;
    }

    /** @param lastTradedTime Last traded time */
    public void setLastTradedTime(long lastTradedTime) {
        this.lastTradedTime = lastTradedTime;
    }

    /** @return Last updated time */
    public long getLastUpdatedTime() {
        return lastUpdatedTime;
    }

    /** @param lastUpdatedTime Last updated time */
    public void setLastUpdatedTime(long lastUpdatedTime) {
        this.lastUpdatedTime = lastUpdatedTime;
    }

    /** @return Low price */
    public double getLowPrice() {
        return lowPrice;
    }

    /** @param lowPrice Low price */
    public void setLowPrice(double lowPrice) {
        this.lowPrice = lowPrice;
    }

    /** @return Last traded price */
    public double getLtp() {
        return ltp;
    }

    /** @param ltp Last traded price */
    public void setLtp(double ltp) {
        this.ltp = ltp;
    }

    /** @return Market lot */
    public int getMktLot() {
        return mktLot;
    }

    /** @param mktLot Market lot */
    public void setMktLot(int mktLot) {
        this.mktLot = mktLot;
    }

    /** @return MSIL token */
    public int getMsilToken() {
        return msilToken;
    }

    /** @param msilToken MSIL token */
    public void setMsilToken(int msilToken) {
        this.msilToken = msilToken;
    }

    /** @return Open price */
    public double getOpenPrice() {
        return openPrice;
    }

    /** @param openPrice Open price */
    public void setOpenPrice(double openPrice) {
        this.openPrice = openPrice;
    }

    /** @return Order value */
    public int getOrd() {
        return ord;
    }

    /** @param ord Order value */
    public void setOrd(int ord) {
        this.ord = ord;
    }

    /** @return Previous close price */
    public double getPrevClose() {
        return prevClose;
    }

    /** @param prevClose Previous close price */
    public void setPrevClose(double prevClose) {
        this.prevClose = prevClose;
    }

    /** @return Series */
    public String getSeries() {
        return series;
    }

    /** @param series Series */
    public void setSeries(String series) {
        this.series = series;
    }

    /** @return Strike price */
    public double getStrikePrice() {
        return strikePrice;
    }

    /** @param strikePrice Strike price */
    public void setStrikePrice(double strikePrice) {
        this.strikePrice = strikePrice;
    }

    /** @return Symbol */
    public String getSymbol() {
        return symbol;
    }

    /** @param symbol Symbol */
    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    /** @return Tick size */
    public double getTicksize() {
        return ticksize;
    }

    /** @param ticksize Tick size */
    public void setTicksize(double ticksize) {
        this.ticksize = ticksize;
    }

    /** @return Token */
    public int getToken() {
        return token;
    }

    /** @param token Token */
    public void setToken(int token) {
        this.token = token;
    }

    /** @return Volume */
    public int getVolume() {
        return volume;
    }

    /** @param volume Volume */
    public void setVolume(int volume) {
        this.volume = volume;
    }

    /** @return Exchange token */
    public int getxExchToken() {
        return xExchToken;
    }

    /** @param xExchToken Exchange token */
    public void setxExchToken(int xExchToken) {
        this.xExchToken = xExchToken;
    }
}