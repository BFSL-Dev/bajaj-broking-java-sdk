package com.bajajbroking.sdk.models;

import com.google.gson.annotations.SerializedName;

/**
 * ExchangeSymbol block containing OHLC and market depth information.
 */
public class ExchangeSymbol {

    /**
     * OHLC (Open, High, Low, Close) price information.
     */
    @SerializedName("ohlc")
    private OHLC ohlc;

    /**
     * Market depth data (bid/ask levels).
     */
    @SerializedName("depth")
    private Depth depth;

    /**
     * Gets OHLC price data.
     * @return OHLC object.
     */
    public OHLC getOhlc() {
        return ohlc;
    }

    /**
     * Sets OHLC price data.
     * @param ohlc OHLC object.
     */
    public void setOhlc(OHLC ohlc) {
        this.ohlc = ohlc;
    }

    /**
     * Gets market depth data.
     * @return Depth object.
     */
    public Depth getDepth() {
        return depth;
    }

    /**
     * Sets market depth data.
     * @param depth Depth object.
     */
    public void setDepth(Depth depth) {
        this.depth = depth;
    }
}
