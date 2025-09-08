package com.bajajbroking.sdk.models;

import com.google.gson.annotations.SerializedName;

/**
 * Represents one depth level entry for bid/ask.
 */
public class DepthEntry {

    /**
     * Quantity available at this level.
     */
    @SerializedName("quantity")
    private int quantity;

    /**
     * Price level.
     */
    @SerializedName("price")
    private double price;

    /**
     * Number of orders at this price level.
     */
    @SerializedName("orders")
    private int orders;

    /**
     * Gets quantity.
     * @return quantity.
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Sets quantity.
     * @param quantity quantity.
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Gets price.
     * @return price.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets price.
     * @param price price.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Gets number of orders.
     * @return orders count.
     */
    public int getOrders() {
        return orders;
    }

    /**
     * Sets number of orders.
     * @param orders orders count.
     */
    public void setOrders(int orders) {
        this.orders = orders;
    }
}
