package com.bajajbroking.sdk.models;

import com.google.gson.annotations.SerializedName;

/**
 * Represents the request body for updating a watchlist.
 */
public class UpdateWatchlistRequest {

    /**
     * The name of the watchlist to update.
     */
    @SerializedName("wlName")
    private String wlName;

    /**
     * The ID of the watchlist to update.
     */
    @SerializedName("wlId")
    private int wlId;

    /**
     * The updated watchlist data in encoded string format (e.g., "0@1333").
     */
    @SerializedName("wlData")
    private String wlData;

    /**
     * Gets the watchlist name.
     * @return the name of the watchlist.
     */
    public String getWlName() {
        return wlName;
    }

    /**
     * Sets the watchlist name.
     * @param wlName the name of the watchlist.
     */
    public void setWlName(String wlName) {
        this.wlName = wlName;
    }

    /**
     * Gets the watchlist ID.
     * @return the ID of the watchlist.
     */
    public int getWlId() {
        return wlId;
    }

    /**
     * Sets the watchlist ID.
     * @param wlId the ID of the watchlist.
     */
    public void setWlId(int wlId) {
        this.wlId = wlId;
    }

    /**
     * Gets the watchlist data string.
     * @return the encoded string representing watchlist symbols.
     */
    public String getWlData() {
        return wlData;
    }

    /**
     * Sets the watchlist data string.
     * @param wlData the encoded string representing watchlist symbols.
     */
    public void setWlData(String wlData) {
        this.wlData = wlData;
    }
}
