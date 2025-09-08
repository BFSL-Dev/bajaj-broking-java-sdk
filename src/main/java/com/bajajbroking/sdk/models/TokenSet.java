package com.bajajbroking.sdk.models;

import com.google.gson.annotations.SerializedName;

/**
 * A wrapper for user id, access token, refresh token.
 */
public class TokenSet {

    @SerializedName("token_type")
    public String tokenType;
    @SerializedName("access_token")
    public String accessToken;
    @SerializedName("refresh_token")
    public String refreshToken;
    @SerializedName("expires_in")
    public int expiresIn;
    /**
     * Retrieves the type of token issued by the authentication server.
     * Commonly this will be "Bearer", which indicates a bearer token is used for authorization.
     *
     * @return Token type (e.g., "Bearer")
     */
    public String getTokenType() {
        return tokenType;
    }

    /**
     * Retrieves the access token string used for authenticating API requests.
     * This token is required to access protected resources in the Bajaj Broking API.
     *
     * @return Access token string
     */
    public String getAccessToken() {
        return accessToken;
    }

    /**
     * Retrieves the refresh token string, which can be used to obtain a new access token
     * without re-authenticating the user.
     *
     * @return Refresh token string
     */
    public String getRefreshToken() {
        return refreshToken;
    }

    /**
     * Retrieves the lifetime duration of the access token in seconds.
     * Indicates how long the access token is valid before it expires.
     *
     * @return Token expiry duration in seconds
     */
    public int getExpiresIn() {
        return expiresIn;
    }
}
