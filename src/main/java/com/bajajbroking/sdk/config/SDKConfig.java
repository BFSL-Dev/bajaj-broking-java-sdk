package com.bajajbroking.sdk.config;

/**
 * Configuration class used to initialize the SDK with required credentials and environment.
 */
public class SDKConfig {
    private final String clientId;
    private final String clientSecret;
    private final Environment environment;
    private boolean logging = false;

    /**
     * Constructor for BajajSdkConfig.
     *
     * @param clientId Client ID provided by Bajaj Broking
     * @param clientSecret Client Secret provided by Bajaj Broking
     * @param environment Target environment (PRODUCTION)
     * @param enableLogging To enable Debug logs (true or false)
     */
    public SDKConfig(String clientId, String clientSecret, Environment environment,boolean enableLogging) {
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.environment = environment;
        this.logging = enableLogging;
    }
    public String getClientId() {
        return clientId;
    }

    public String getClientSecret() {
        return clientSecret;
    }

    /**
     * Constructs the full base URL including API version.
     * @return full base API URL
     */
    public String getBaseUrl() {
        return environment.getBaseUrl();
    }

    /**
     * Returns the WebSocket stream URL associated with the environment.
     * @return WebSocket URL
     */
    public String getStreamUrl() {
        return environment.getStreamUrl();
    }

    public boolean getLogging() {
        return logging;
    }
}

