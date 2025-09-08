package com.bajajbroking.sdk.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * Represents a user watchlist including all watchlist items and symbols.
 */
public class Watchlist {

    /**
     * User ID associated with the watchlists.
     */
    @SerializedName("userId")
    private String userId;

    /**
     * List of watchlist items.
     */
    @SerializedName("wlItems")
    private List<WatchlistItem> watchlistItems;

    /**
     * Gets the user ID.
     *
     * @return userId User ID associated with the watchlist.
     */
    public String getUserId() {
        return userId;
    }

    /**
     * Sets the user ID.
     *
     * @param userId User ID associated with the watchlist.
     */
    public void setUserId(String userId) {
        this.userId = userId;
    }

    /**
     * Gets the list of watchlist items.
     *
     * @return List of WatchlistItem
     */
    public List<WatchlistItem> getWatchlistItems() {
        return watchlistItems;
    }

    /**
     * Sets the list of watchlist items.
     *
     * @param watchlistItems List of WatchlistItem
     */
    public void setWatchlistItems(List<WatchlistItem> watchlistItems) {
        this.watchlistItems = watchlistItems;
    }
}
