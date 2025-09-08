package com.bajajbroking.sdk.models;

import com.google.gson.annotations.SerializedName;

/**
 * Model representing the order request payload for placing an order.
 */
public class OrderRequest {

    /**
     * Order quantity to be placed.
     */
    @SerializedName("qty")
    private Integer quantity;

    /**
     * Exchange in which instrument is listed (NSE, BSE, etc.).
     */
    @SerializedName("exchange")
    private String exchange;

    /**
     * Transaction type of the order (BUY or SELL).
     */
    @SerializedName("buy_sell")
    private String buySell;

    /**
     * Tag or remark for the order.
     */
    @SerializedName("order_tag")
    private String orderTag;

    /**
     * Type of order (RL, RL-M, SL, SL-M etc.).
     */
    @SerializedName("order_type")
    private String orderType;

    /**
     * Product type (D, N, I, M).
     */
    @SerializedName("product")
    private String product;

    /**
     * Validity of the order (DAY, IOC, etc.).
     */
    @SerializedName("validity")
    private String validity;

    /**
     * Stop loss trigger price.
     */
    @SerializedName("sl_price")
    private Double slPrice;

    /**
     * Limit price for the order.
     */
    @SerializedName("limit_price")
    private Double limitPrice;

    /**
     * After Market Order flag (Yes/No).
     */
    @SerializedName("amo")
    private String amo;

    /**
     * Disclosed quantity.
     */
    @SerializedName("disc_qty")
    private Integer discQty;

    /**
     * Trading symbol of the instrument.
     */
    @SerializedName("symbol")
    private String symbol;

    // ---------------- GETTERS & SETTERS with retained JavaDocs ----------------

    /**
     * Retrieves the order quantity to be placed.
     * @return order quantity
     */
    public Integer getQuantity() {
        return quantity;
    }

    /**
     * Sets the order quantity to be placed.
     * @param quantity order quantity
     */
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    /**
     * Retrieves the exchange where the instrument is listed.
     * @return exchange code (e.g., NSE, BSE)
     */
    public String getExchange() {
        return exchange;
    }

    /**
     * Sets the exchange where the instrument is listed.
     * @param exchange exchange code (e.g., NSE, BSE)
     */
    public void setExchange(String exchange) {
        this.exchange = exchange;
    }

    /**
     * Retrieves the transaction type of the order (BUY or SELL).
     * @return transaction type
     */
    public String getBuySell() {
        return buySell;
    }

    /**
     * Sets the transaction type of the order (BUY or SELL).
     * @param buySell transaction type
     */
    public void setBuySell(String buySell) {
        this.buySell = buySell;
    }

    /**
     * Retrieves the order tag or reference provided for tracking.
     * @return order tag
     */
    public String getOrderTag() {
        return orderTag;
    }

    /**
     * Sets the order tag or reference for tracking the order.
     * @param orderTag order tag
     */
    public void setOrderTag(String orderTag) {
        this.orderTag = orderTag;
    }

    /**
     * Retrieves the type of order (LIMIT, MARKET, SL-M, RL-M, etc.).
     * @return order type
     */
    public String getOrderType() {
        return orderType;
    }

    /**
     * Sets the type of order (LIMIT, MARKET, SL-M, RL-M, etc.).
     * @param orderType order type
     */
    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    /**
     * Retrieves the product type (D, N, I, M).
     * @return product type
     */
    public String getProduct() {
        return product;
    }

    /**
     * Sets the product type (D, N, I, M).
     * @param product product type
     */
    public void setProduct(String product) {
        this.product = product;
    }

    /**
     * Retrieves the validity of the order (DAY, IOC, etc.).
     * @return order validity
     */
    public String getValidity() {
        return validity;
    }

    /**
     * Sets the validity of the order (DAY, IOC, etc.).
     * @param validity order validity
     */
    public void setValidity(String validity) {
        this.validity = validity;
    }

    /**
     * Retrieves the stop loss trigger price for the order.
     * @return stop loss trigger price
     */
    public Double getSlPrice() {
        return slPrice;
    }

    /**
     * Sets the stop loss trigger price for the order.
     * @param slPrice stop loss trigger price
     */
    public void setSlPrice(Double slPrice) {
        this.slPrice = slPrice;
    }

    /**
     * Retrieves the limit price for the order.
     * @return limit price
     */
    public Double getLimitPrice() {
        return limitPrice;
    }

    /**
     * Sets the limit price for the order.
     * @param limitPrice limit price
     */
    public void setLimitPrice(Double limitPrice) {
        this.limitPrice = limitPrice;
    }

    /**
     * Retrieves whether the order is an After Market Order (AMO).
     * @return AMO flag (Yes/No)
     */
    public String getAmo() {
        return amo;
    }

    /**
     * Sets whether the order is an After Market Order (AMO).
     * @param amo AMO flag (Yes/No)
     */
    public void setAmo(String amo) {
        this.amo = amo;
    }

    /**
     * Retrieves the disclosed quantity for the order.
     * @return disclosed quantity
     */
    public Integer getDiscQty() {
        return discQty;
    }

    /**
     * Sets the disclosed quantity for the order.
     * @param discQty disclosed quantity
     */
    public void setDiscQty(Integer discQty) {
        this.discQty = discQty;
    }

    /**
     * Retrieves the trading symbol of the instrument.
     * @return trading symbol
     */
    public String getSymbol() {
        return symbol;
    }

    /**
     * Sets the trading symbol of the instrument.
     * @param symbol trading symbol
     */
    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }
}
