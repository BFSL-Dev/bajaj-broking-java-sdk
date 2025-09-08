package com.bajajbroking.sdk.models;

import com.google.gson.annotations.SerializedName;

/**
 * Represents an individual position entry from the position book response.
 * Contains full position details including quantities, prices, P&L, instrument info, and valuation.
 */
public class Position {

    /**
     * Exchange where the instrument is traded (e.g., NSE, BSE).
     */
    @SerializedName("exchange")
    private String exchange;

    /**
     * Minimum tick size allowed for price movement of this instrument.
     */
    @SerializedName("ticksize")
    private double tickSize;

    /**
     * Market lot size for the instrument.
     */
    @SerializedName("mktLot")
    private int marketLot;

    /**
     * International Securities Identification Number.
     */
    @SerializedName("isin")
    private String isin;

    /**
     * Trading series (e.g., EQ, BE, BL).
     */
    @SerializedName("series")
    private String series;

    /**
     * Instrument type (EQ, FUT, OPT etc).
     */
    @SerializedName("instType")
    private String instrumentType;

    /**
     * Exchange token identifier for instrument.
     */
    @SerializedName("xExchToken")
    private int exchangeToken;

    /**
     * Expiry date (for derivatives, otherwise 0).
     */
    @SerializedName("expiry")
    private long expiry;

    /**
     * Option type (CE for Call, PE for Put, blank for equity).
     */
    @SerializedName("optType")
    private String optionType;

    /**
     * Trading symbol.
     */
    @SerializedName("symbol")
    private String symbol;

    /**
     * Product type (D - Delivery, I - Intraday, N - Normal).
     */
    @SerializedName("product")
    private String product;

    /**
     * Buy quantity.
     */
    @SerializedName("buy_qty")
    private int buyQty;

    /**
     * Average buy price.
     */
    @SerializedName("avg_buy_price")
    private double avgBuyPrice;

    /**
     * Buy value = buyQty * avgBuyPrice.
     */
    @SerializedName("buy_value")
    private double buyValue;

    /**
     * Sell quantity.
     */
    @SerializedName("sell_qty")
    private int sellQty;

    /**
     * Average sell price.
     */
    @SerializedName("avg_sell_price")
    private double avgSellPrice;

    /**
     * Sell value = sellQty * avgSellPrice.
     */
    @SerializedName("sell_value")
    private double sellValue;

    /**
     * Net quantity = buyQty - sellQty.
     */
    @SerializedName("net_qty")
    private int netQty;

    /**
     * Net price.
     */
    @SerializedName("net_price")
    private double netPrice;

    /**
     * Net value = netQty * netPrice.
     */
    @SerializedName("net_value")
    private double netValue;

    /**
     * Carry forward buy value.
     */
    @SerializedName("cf_buy_value")
    private double cfBuyValue;

    /**
     * Carry forward sell value.
     */
    @SerializedName("cf_sell_value")
    private double cfSellValue;

    /**
     * Carry forward net price.
     */
    @SerializedName("cf_net_price")
    private double cfNetPrice;

    /**
     * Last traded price.
     */
    @SerializedName("ltp")
    private double ltp;

    /**
     * Previous close price.
     */
    @SerializedName("pclose_price")
    private double previousClosePrice;

    /**
     * Unsettled quantity.
     */
    @SerializedName("unsetteled_quantity")
    private int unsettledQuantity;

    /**
     * Position type (DAY1, NETWISE etc).
     */
    @SerializedName("type")
    private String type;

    /**
     * Strike price (applicable for options only).
     */
    @SerializedName("strikePrice")
    private double strikePrice;

    /**
     * Booked profit & loss (realized P&L).
     */
    @SerializedName("bookedpnl")
    private double bookedPnl;

    /**
     * Mark-to-market profit & loss (unrealized P&L).
     */
    @SerializedName("m2mpnl")
    private double m2mPnl;

    // ----------------------------------------------------------
    // Getters & Setters (with complete JavaDocs for SDK release)
    // ----------------------------------------------------------

    /**
     * Get exchange where the instrument is traded.
     *
     * @return exchange name (NSE, BSE etc)
     */
    public String getExchange() {
        return exchange;
    }

    /**
     * Set exchange where instrument is traded.
     *
     * @param exchange exchange name (NSE, BSE etc)
     */
    public void setExchange(String exchange) {
        this.exchange = exchange;
    }

    /**
     * Get tick size allowed.
     *
     * @return minimum price movement.
     */
    public double getTickSize() {
        return tickSize;
    }

    /**
     * Set tick size allowed.
     *
     * @param tickSize minimum price movement.
     */
    public void setTickSize(double tickSize) {
        this.tickSize = tickSize;
    }

    /**
     * Get market lot.
     *
     * @return market lot size.
     */
    public int getMarketLot() {
        return marketLot;
    }

    /**
     * Set market lot.
     *
     * @param marketLot market lot size.
     */
    public void setMarketLot(int marketLot) {
        this.marketLot = marketLot;
    }

    /**
     * Get ISIN code.
     *
     * @return ISIN code.
     */
    public String getIsin() {
        return isin;
    }

    /**
     * Set ISIN code.
     *
     * @param isin ISIN code.
     */
    public void setIsin(String isin) {
        this.isin = isin;
    }

    /**
     * Get series code.
     *
     * @return trading series (EQ, BE, etc).
     */
    public String getSeries() {
        return series;
    }

    /**
     * Set series code.
     *
     * @param series trading series (EQ, BE, etc).
     */
    public void setSeries(String series) {
        this.series = series;
    }

    /**
     * Get instrument type.
     *
     * @return type (EQ, FUT, OPT).
     */
    public String getInstrumentType() {
        return instrumentType;
    }

    /**
     * Set instrument type.
     *
     * @param instrumentType type (EQ, FUT, OPT).
     */
    public void setInstrumentType(String instrumentType) {
        this.instrumentType = instrumentType;
    }

    /**
     * Get exchange token.
     *
     * @return exchange token.
     */
    public int getExchangeToken() {
        return exchangeToken;
    }

    /**
     * Set exchange token.
     *
     * @param exchangeToken token ID.
     */
    public void setExchangeToken(int exchangeToken) {
        this.exchangeToken = exchangeToken;
    }

    /**
     * Get expiry date.
     *
     * @return expiry in epoch.
     */
    public long getExpiry() {
        return expiry;
    }

    /**
     * Set expiry date.
     *
     * @param expiry expiry in epoch.
     */
    public void setExpiry(long expiry) {
        this.expiry = expiry;
    }

    /**
     * Get option type.
     *
     * @return CE/PE or blank.
     */
    public String getOptionType() {
        return optionType;
    }

    /**
     * Set option type.
     *
     * @param optionType CE/PE or blank.
     */
    public void setOptionType(String optionType) {
        this.optionType = optionType;
    }

    /**
     * Get trading symbol.
     *
     * @return symbol.
     */
    public String getSymbol() {
        return symbol;
    }

    /**
     * Set trading symbol.
     *
     * @param symbol trading symbol.
     */
    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    /**
     * Get product code.
     *
     * @return product code.
     */
    public String getProduct() {
        return product;
    }

    /**
     * Set product code.
     *
     * @param product product code.
     */
    public void setProduct(String product) {
        this.product = product;
    }

    /**
     * Get buy quantity.
     *
     * @return quantity.
     */
    public int getBuyQty() {
        return buyQty;
    }

    /**
     * Set buy quantity.
     *
     * @param buyQty quantity.
     */
    public void setBuyQty(int buyQty) {
        this.buyQty = buyQty;
    }

    /**
     * Get average buy price.
     *
     * @return avg buy price.
     */
    public double getAvgBuyPrice() {
        return avgBuyPrice;
    }

    /**
     * Set average buy price.
     *
     * @param avgBuyPrice price.
     */
    public void setAvgBuyPrice(double avgBuyPrice) {
        this.avgBuyPrice = avgBuyPrice;
    }

    /**
     * Get total buy value.
     *
     * @return buy value.
     */
    public double getBuyValue() {
        return buyValue;
    }

    /**
     * Set total buy value.
     *
     * @param buyValue value.
     */
    public void setBuyValue(double buyValue) {
        this.buyValue = buyValue;
    }

    /**
     * Get sell quantity.
     *
     * @return quantity.
     */
    public int getSellQty() {
        return sellQty;
    }

    /**
     * Set sell quantity.
     *
     * @param sellQty quantity.
     */
    public void setSellQty(int sellQty) {
        this.sellQty = sellQty;
    }

    /**
     * Get average sell price.
     *
     * @return avg sell price.
     */
    public double getAvgSellPrice() {
        return avgSellPrice;
    }

    /**
     * Set average sell price.
     *
     * @param avgSellPrice price.
     */
    public void setAvgSellPrice(double avgSellPrice) {
        this.avgSellPrice = avgSellPrice;
    }

    /**
     * Get sell value.
     *
     * @return value.
     */
    public double getSellValue() {
        return sellValue;
    }

    /**
     * Set sell value.
     *
     * @param sellValue value.
     */
    public void setSellValue(double sellValue) {
        this.sellValue = sellValue;
    }

    /**
     * Get net quantity.
     *
     * @return net qty.
     */
    public int getNetQty() {
        return netQty;
    }

    /**
     * Set net quantity.
     *
     * @param netQty qty.
     */
    public void setNetQty(int netQty) {
        this.netQty = netQty;
    }

    /**
     * Get net price.
     *
     * @return price.
     */
    public double getNetPrice() {
        return netPrice;
    }

    /**
     * Set net price.
     *
     * @param netPrice price.
     */
    public void setNetPrice(double netPrice) {
        this.netPrice = netPrice;
    }

    /**
     * Get net value.
     *
     * @return value.
     */
    public double getNetValue() {
        return netValue;
    }

    /**
     * Set net value.
     *
     * @param netValue value.
     */
    public void setNetValue(double netValue) {
        this.netValue = netValue;
    }

    /**
     * Get carry forward buy value.
     *
     * @return cf buy value.
     */
    public double getCfBuyValue() {
        return cfBuyValue;
    }

    /**
     * Set carry forward buy value.
     *
     * @param cfBuyValue value.
     */
    public void setCfBuyValue(double cfBuyValue) {
        this.cfBuyValue = cfBuyValue;
    }

    /**
     * Get carry forward sell value.
     *
     * @return cf sell value.
     */
    public double getCfSellValue() {
        return cfSellValue;
    }

    /**
     * Set carry forward sell value.
     *
     * @param cfSellValue value.
     */
    public void setCfSellValue(double cfSellValue) {
        this.cfSellValue = cfSellValue;
    }

    /**
     * Get carry forward net price.
     *
     * @return price.
     */
    public double getCfNetPrice() {
        return cfNetPrice;
    }

    /**
     * Set carry forward net price.
     *
     * @param cfNetPrice price.
     */
    public void setCfNetPrice(double cfNetPrice) {
        this.cfNetPrice = cfNetPrice;
    }

    /**
     * Get last traded price.
     *
     * @return ltp.
     */
    public double getLtp() {
        return ltp;
    }

    /**
     * Set last traded price.
     *
     * @param ltp price.
     */
    public void setLtp(double ltp) {
        this.ltp = ltp;
    }

    /**
     * Get previous close price.
     *
     * @return price.
     */
    public double getPreviousClosePrice() {
        return previousClosePrice;
    }

    /**
     * Set previous close price.
     *
     * @param previousClosePrice price.
     */
    public void setPreviousClosePrice(double previousClosePrice) {
        this.previousClosePrice = previousClosePrice;
    }

    /**
     * Get unsettled quantity.
     *
     * @return qty.
     */
    public int getUnsettledQuantity() {
        return unsettledQuantity;
    }

    /**
     * Set unsettled quantity.
     *
     * @param unsettledQuantity qty.
     */
    public void setUnsettledQuantity(int unsettledQuantity) {
        this.unsettledQuantity = unsettledQuantity;
    }

    /**
     * Get position type.
     *
     * @return type.
     */
    public String getType() {
        return type;
    }

    /**
     * Set position type.
     *
     * @param type type.
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Get strike price.
     *
     * @return strike.
     */
    public double getStrikePrice() {
        return strikePrice;
    }

    /**
     * Set strike price.
     *
     * @param strikePrice price.
     */
    public void setStrikePrice(double strikePrice) {
        this.strikePrice = strikePrice;
    }

    /**
     * Get booked P&L.
     *
     * @return P&L.
     */
    public double getBookedPnl() {
        return bookedPnl;
    }

    /**
     * Set booked P&L.
     *
     * @param bookedPnl P&L.
     */
    public void setBookedPnl(double bookedPnl) {
        this.bookedPnl = bookedPnl;
    }

    /**
     * Get M2M P&L.
     *
     * @return P&L.
     */
    public double getM2mPnl() {
        return m2mPnl;
    }

    /**
     * Set M2M P&L.
     *
     * @param m2mPnl P&L.
     */
    public void setM2mPnl(double m2mPnl) {
        this.m2mPnl = m2mPnl;
    }
}
