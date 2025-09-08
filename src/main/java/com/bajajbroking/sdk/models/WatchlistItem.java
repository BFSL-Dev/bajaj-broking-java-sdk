package com.bajajbroking.sdk.models;

import com.google.gson.annotations.SerializedName;

import java.util.List;

/**
 * Represents a single watchlist, including its ID, name, and associated symbol data.
 */
public class WatchlistItem {

    /**
     * Watchlist ID.
     */
    @SerializedName("wlId")
    private int wlId;

    /**
     * Name of the watchlist.
     */
    @SerializedName("wlName")
    private String wlName;

    /**
     * Symbol data under this watchlist.
     */
    @SerializedName("wlData")
    private List<WatchlistData> wlData;

    /**
     * Gets the watchlist ID.
     *
     * @return Watchlist ID
     */
    public int getWlId() {
        return wlId;
    }

    /**
     * Sets the watchlist ID.
     *
     * @param wlId Watchlist ID
     */
    public void setWlId(int wlId) {
        this.wlId = wlId;
    }

    /**
     * Gets the watchlist name.
     *
     * @return Watchlist name
     */
    public String getWlName() {
        return wlName;
    }

    /**
     * Sets the watchlist name.
     *
     * @param wlName Watchlist name
     */
    public void setWlName(String wlName) {
        this.wlName = wlName;
    }

    /**
     * Gets the list of symbols in the watchlist.
     *
     * @return List of WatchlistData
     */
    public List<WatchlistData> getWlData() {
        return wlData;
    }

    /**
     * Sets the list of symbols in the watchlist.
     *
     * @param wlData List of WatchlistData
     */
    public void setWlData(List<WatchlistData> wlData) {
        this.wlData = wlData;
    }
}
