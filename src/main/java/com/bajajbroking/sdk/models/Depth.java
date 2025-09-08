package com.bajajbroking.sdk.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Market depth containing both buy and sell side levels.
 */
public class Depth {

    /**
     * Buy side depth entries (bids).
     */
    @SerializedName("buy")
    private List<DepthEntry> buy;

    /**
     * Sell side depth entries (asks).
     */
    @SerializedName("sell")
    private List<DepthEntry> sell;

    /**
     * Gets buy side depth entries.
     * @return list of DepthEntry.
     */
    public List<DepthEntry> getBuy() {
        return buy;
    }

    /**
     * Sets buy side depth entries.
     * @param buy list of DepthEntry.
     */
    public void setBuy(List<DepthEntry> buy) {
        this.buy = buy;
    }

    /**
     * Gets sell side depth entries.
     * @return list of DepthEntry.
     */
    public List<DepthEntry> getSell() {
        return sell;
    }

    /**
     * Sets sell side depth entries.
     * @param sell list of DepthEntry.
     */
    public void setSell(List<DepthEntry> sell) {
        this.sell = sell;
    }
}
