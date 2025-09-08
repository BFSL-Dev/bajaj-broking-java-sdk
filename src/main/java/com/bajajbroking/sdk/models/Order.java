package com.bajajbroking.sdk.models;

import com.google.gson.annotations.SerializedName;

import java.util.Date;

/**
 * Model representing an order response returned from Bajaj Broking Open API.
 * This includes complete order lifecycle fields such as order placement, execution, status, quantity, prices, timestamps, and platform info.
 */
public class Order {

    @SerializedName("exch_order_id")
    private String exchangeOrderId;

    @SerializedName("disc_qty")
    private Integer disclosedQuantity;

    @SerializedName("validity")
    private String validity;

    @SerializedName("symbol")
    private String symbol;

    @SerializedName("order_type")
    private String orderType;

    @SerializedName("sl_price")
    private Double stopLossPrice;

    @SerializedName("error_reason")
    private String errorReason;

    @SerializedName("limit_price")
    private Double limitPrice;

    @SerializedName(value = "order_status", alternate = { "acOrdStatus" })
    private String status;

    @SerializedName("product")
    private String product;

    @SerializedName("exchange")
    private String exchange;

    @SerializedName("rms_order_id")
    private String orderId;

    @SerializedName("pending_qty")
    private Integer pendingQuantity;

    @SerializedName("order_time")
    private Date orderTimestamp;

    @SerializedName("exch_time")
    private Date exchangeTimestamp;

    @SerializedName("trade_time")
    private Date tradeTimestamp;

    @SerializedName("buy_sell")
    private String buySell;

    @SerializedName("traded_qty")
    private Integer tradedQuantity;

    @SerializedName("trade_price")
    private Integer tradedPrice;

    @SerializedName("qty")
    private Integer quantity;

    @SerializedName("amo")
    private String afterMarketOrder;

    @SerializedName("order_tag")
    private String tag;

    @SerializedName("fullName")
    private String fullName;

    @SerializedName("token")
    private Integer token;

    @SerializedName("initiated_by")
    private String initiatedBy;

    @SerializedName("modified_by")
    private String modifiedBy;

    @SerializedName("instType")
    private String instrumentType;

    /**
     * Retrieves the exchange order ID assigned by the exchange after successful order placement.
     *
     * @return Exchange order ID.
     */
    public String getExchangeOrderId() {
        return exchangeOrderId;
    }

    /**
     * Sets the exchange order ID assigned by the exchange after order placement.
     *
     * @param exchangeOrderId Exchange order ID.
     */
    public void setExchangeOrderId(String exchangeOrderId) {
        this.exchangeOrderId = exchangeOrderId;
    }

    /**
     * Retrieves the disclosed quantity for the order.
     *
     * @return Disclosed quantity.
     */
    public Integer getDisclosedQuantity() {
        return disclosedQuantity;
    }

    /**
     * Sets the disclosed quantity for the order.
     *
     * @param disclosedQuantity Disclosed quantity.
     */
    public void setDisclosedQuantity(Integer disclosedQuantity) {
        this.disclosedQuantity = disclosedQuantity;
    }

    /**
     * Retrieves the validity of the order (e.g. DAY, IOC).
     *
     * @return Order validity.
     */
    public String getValidity() {
        return validity;
    }

    /**
     * Sets the validity of the order (e.g. DAY, IOC).
     *
     * @param validity Order validity.
     */
    public void setValidity(String validity) {
        this.validity = validity;
    }

    /**
     * Retrieves the trading symbol of the instrument (e.g. RELIANCE-EQ).
     *
     * @return Trading symbol.
     */
    public String getSymbol() {
        return symbol;
    }

    /**
     * Sets the trading symbol of the instrument.
     *
     * @param symbol Trading symbol.
     */
    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    /**
     * Retrieves the order type (LIMIT, MARKET, RL, etc).
     *
     * @return Order type.
     */
    public String getOrderType() {
        return orderType;
    }

    /**
     * Sets the order type (LIMIT, MARKET, RL, etc).
     *
     * @param orderType Order type.
     */
    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    /**
     * Retrieves the stop-loss trigger price.
     *
     * @return Trigger price.
     */
    public Double getStopLossPrice() {
        return stopLossPrice;
    }

    /**
     * Sets the stop-loss trigger price.
     *
     * @param stopLossPrice Trigger price.
     */
    public void setTriggerPrice(Double stopLossPrice) {
        this.stopLossPrice = stopLossPrice;
    }

    /**
     * Retrieves the error reason if order processing failed.
     *
     * @return Error reason.
     */
    public String getErrorReason() {
        return errorReason;
    }

    /**
     * Sets the error reason for order processing failure.
     *
     * @param errorReason Error reason.
     */
    public void setErrorReason(String errorReason) {
        this.errorReason = errorReason;
    }

    /**
     * Retrieves the limit price set for the order.
     *
     * @return Limit price.
     */
    public Double getLimitPrice() {
        return limitPrice;
    }

    /**
     * Sets the limit price for the order.
     *
     * @param limitPrice Limit price.
     */
    public void setLimitPrice(Double limitPrice) {
        this.limitPrice = limitPrice;
    }

    /**
     * Retrieves the current status of the order (e.g. COMPLETE, OPEN, CANCELLED).
     *
     * @return Order status.
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets the current status of the order.
     *
     * @param status Order status.
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Retrieves the product code associated with the order (D, N, I, M).
     *
     * @return Product code.
     */
    public String getProduct() {
        return product;
    }

    /**
     * Sets the product code for the order.
     *
     * @param product Product code.
     */
    public void setProduct(String product) {
        this.product = product;
    }

    /**
     * Retrieves the exchange where the order was placed.
     *
     * @return Exchange.
     */
    public String getExchange() {
        return exchange;
    }

    /**
     * Sets the exchange where the order was placed.
     *
     * @param exchange Exchange.
     */
    public void setExchange(String exchange) {
        this.exchange = exchange;
    }

    /**
     * Retrieves the RMS order ID assigned internally.
     *
     * @return RMS order ID.
     */
    public String getOrderId() {
        return orderId;
    }

    /**
     * Sets the RMS order ID.
     *
     * @param orderId RMS order ID.
     */
    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    /**
     * Retrieves the pending quantity remaining for execution.
     *
     * @return Pending quantity.
     */
    public Integer getPendingQuantity() {
        return pendingQuantity;
    }

    /**
     * Sets the pending quantity.
     *
     * @param pendingQuantity Pending quantity.
     */
    public void setPendingQuantity(Integer pendingQuantity) {
        this.pendingQuantity = pendingQuantity;
    }

    /**
     * Retrieves the client-side order placement timestamp.
     *
     * @return Order timestamp.
     */
    public Date getOrderTimestamp() {
        return orderTimestamp;
    }

    /**
     * Sets the client-side order placement timestamp.
     *
     * @param orderTimestamp Order timestamp.
     */
    public void setOrderTimestamp(Date orderTimestamp) {
        this.orderTimestamp = orderTimestamp;
    }

    /**
     * Retrieves the exchange acknowledgement timestamp.
     *
     * @return Exchange timestamp.
     */
    public Date getExchangeTimestamp() {
        return exchangeTimestamp;
    }

    /**
     * Sets the exchange acknowledgement timestamp.
     *
     * @param exchangeTimestamp Exchange timestamp.
     */
    public void setExchangeTimestamp(Date exchangeTimestamp) {
        this.exchangeTimestamp = exchangeTimestamp;
    }
    /**
     * Retrieves the trade acknowledgement timestamp.
     *
     * @return Trade timestamp.
     */
    public Date getTradeTimestamp() {
        return tradeTimestamp;
    }

    /**
     * Sets the trade acknowledgement timestamp.
     *
     * @param tradeTimestamp Trade timestamp.
     */
    public void setTradeTimestamp(Date tradeTimestamp) {
        this.tradeTimestamp = tradeTimestamp;
    }
    /**
     * Retrieves the transaction type for the order (BUY/SELL).
     *
     * @return Transaction type.
     */
    public String getbuySell() {
        return buySell;
    }

    /**
     * Sets the transaction type for the order.
     *
     * @param buySell Transaction type.
     */
    public void setTransactionType(String buySell) {
        this.buySell = buySell;
    }

    /**
     * Retrieves the Traded quantity of the order.
     *
     * @return Traded quantity.
     */
    public Integer getTradedQuantity() {
        return tradedQuantity;
    }

    /**
     * Sets the traded quantity of the order.
     *
     * @param tradedQuantity Traded quantity.
     */
    public void setTradedQuantity(Integer tradedQuantity) {
        this.tradedQuantity = tradedQuantity;
    }

    /**
     * Retrieves the Traded Price of the order.
     *
     * @return Traded Price.
     */
    public Integer getTradedPrice() {
        return tradedPrice;
    }

    /**
     * Sets the traded Price of the order.
     *
     * @param tradedPrice Traded Price.
     */
    public void setTradedPrice(Integer tradedPrice) {
        this.tradedPrice = tradedPrice;
    }
    /**
     * Retrieves the total quantity of the order.
     *
     * @return Total quantity.
     */
    public Integer getQuantity() {
        return quantity;
    }

    /**
     * Sets the total quantity of the order.
     *
     * @param quantity Total quantity.
     */
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    /**
     * Retrieves the After Market Order (AMO) flag.
     *
     * @return AMO flag.
     */
    public String getAfterMarketOrder() {
        return afterMarketOrder;
    }

    /**
     * Sets the After Market Order (AMO) flag.
     *
     * @param afterMarketOrder AMO flag.
     */
    public void setAfterMarketOrder(String afterMarketOrder) {
        this.afterMarketOrder = afterMarketOrder;
    }

    /**
     * Retrieves the tag attached to the order.
     *
     * @return Order tag.
     */
    public String getTag() {
        return tag;
    }

    /**
     * Sets the tag attached to the order.
     *
     * @param tag Order tag.
     */
    public void setTag(String tag) {
        this.tag = tag;
    }

    /**
     * Retrieves the full name of the instrument.
     *
     * @return Instrument full name.
     */
    public String getFullName() {
        return fullName;
    }

    /**
     * Sets the full name of the instrument.
     *
     * @param fullName Instrument full name.
     */
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    /**
     * Retrieves the token ID of the instrument.
     *
     * @return Token ID.
     */
    public Integer getToken() {
        return token;
    }

    /**
     * Sets the token ID of the instrument.
     *
     * @param token Token ID.
     */
    public void setToken(Integer token) {
        this.token = token;
    }

    /**
     * Retrieves who initiated the order (platform/user).
     *
     * @return Initiated by.
     */
    public String getInitiatedBy() {
        return initiatedBy;
    }

    /**
     * Sets who initiated the order.
     *
     * @param initiatedBy Initiated by.
     */
    public void setInitiatedBy(String initiatedBy) {
        this.initiatedBy = initiatedBy;
    }

    /**
     * Retrieves who modified the order last.
     *
     * @return Modified by.
     */
    public String getModifiedBy() {
        return modifiedBy;
    }

    /**
     * Sets who modified the order last.
     *
     * @param modifiedBy Modified by.
     */
    public void setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    /**
     * Retrieves instrument type.
     *
     * @return Instrument type.
     */
    public String getInstrumentType() {
        return instrumentType;
    }

    /**
     * Sets instrument type.
     *
     * @param instrumentType Instrument type.
     */
    public void setInstrumentType(String instrumentType) {
        this.instrumentType = instrumentType;
    }
}
