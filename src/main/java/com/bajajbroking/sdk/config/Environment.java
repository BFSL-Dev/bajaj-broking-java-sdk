package com.bajajbroking.sdk.config;
/**
 * Enum representing available environments for the SDK.
 * Each environment maps to a specific root API URL.
 */
public enum Environment {

    PRODUCTION("https://bridgelink.bajajbroking.in/api","wss://feed.bajajfinservsecurities.in/ws/v1");

    private final String baseUrl;
    private final String streamUrl;

    Environment(String baseUrl,String streamUrl) {
        this.baseUrl = baseUrl;
        this.streamUrl = streamUrl;
    }

    /**
     * Returns the base URL associated with the environment.
     * @return base API URL
     */
    public String getBaseUrl() {
        return baseUrl;
    }
    /**
     * Returns the WebSocket stream URL associated with the environment.
     * @return WebSocket URL
     */
    public String getStreamUrl() {
        return streamUrl;
    }
}