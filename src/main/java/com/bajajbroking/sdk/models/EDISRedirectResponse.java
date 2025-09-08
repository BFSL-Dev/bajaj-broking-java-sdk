package com.bajajbroking.sdk.models;

import java.util.List;

/**
 * Represents the EDIS redirection response containing the redirect URL,
 * listener status URL, and request parameters.
 */
public class EDISRedirectResponse {

    /**
     * The URL to which the client must be redirected to initiate EDIS verification.
     */
    private String url;

    /**
     * The URL to poll or listen for the EDIS status update.
     */
    private String listenUrl;

    /**
     * Parameters required to be submitted in the redirect request.
     */
    private List<EDISRedirectParam> params;

    /**
     * Gets the redirect URL.
     * @return URL for EDIS verification
     */
    public String getUrl() {
        return url;
    }

    /**
     * Sets the redirect URL.
     * @param url the EDIS verification URL
     */
    public void setUrl(String url) {
        this.url = url;
    }

    /**
     * Gets the listener URL for EDIS status.
     * @return listener URL
     */
    public String getListenUrl() {
        return listenUrl;
    }

    /**
     * Sets the listener URL for EDIS status.
     * @param listenUrl the URL to listen for EDIS status
     */
    public void setListenUrl(String listenUrl) {
        this.listenUrl = listenUrl;
    }

    /**
     * Gets the list of redirect parameters.
     * @return list of EDIS redirect parameters
     */
    public List<EDISRedirectParam> getParams() {
        return params;
    }

    /**
     * Sets the list of redirect parameters.
     * @param params list of EDIS redirect parameters
     */
    public void setParams(List<EDISRedirectParam> params) {
        this.params = params;
    }
}
