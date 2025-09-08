package com.bajajbroking.sdk.models;

import com.google.gson.annotations.SerializedName;

/**
 * A wrapper for profile response.
 */
public class Profile {

    @SerializedName("userId")
    private String userId;
    @SerializedName("email")
    private String email;
    @SerializedName("user_name")
    private String userName;
    @SerializedName("exchanges")
    private String[] exchanges;
    @SerializedName("poa")
    private String poa;
    @SerializedName("mobile")
    private String mobile;
    @SerializedName("pan")
    private String pan;
    /**
    * Retrieves the unique identifier assigned to the user by the Bajaj Broking platform.
    *
    * @return Unique user identifier (e.g., trading account ID)
    */
    public String getUserId() {
        return userId;
    }

    /**
    * Retrieves the email address registered with the user's trading account.
    *
    * @return Registered email address used for communication and login
    */
    public String getEmail() {
        return email;
    }

    /**
    * Retrieves the full name of the user as per official KYC or onboarding documents.
    *
    * @return Full name of the user
    */
    public String getUserName() {
        return userName;
    }

    /**
    * Retrieves the list of exchanges that the user is registered and enabled for trading on.
    * Common values include NSE (National Stock Exchange) and BSE (Bombay Stock Exchange).
    *
    * @return Array of registered exchange identifiers
    */
    public String[] getExchanges() {
        return exchanges;
    }

    /**
    * Retrieves the Power of Attorney (POA) status for the user's account.
    * Indicates whether POA is active or required for certain operations.
    *
    * @return POA status as a string (e.g., "Active", "Pending", "Inactive")
    */
    public String getPoa() {
        return poa;
    }

    /**
    * Retrieves the mobile number linked to the user's account.
    * This is typically used for verification and communication purposes.
    *
    * @return Registered mobile phone number
    */
    public String getMobile() {
        return mobile;
    }

    /**
    * Retrieves the Permanent Account Number (PAN) associated with the user.
    * PAN is a government-issued identification number required for trading and taxation purposes.
    *
    * @return PAN number of the user
    */
    public String getPan() {
        return pan;
    }
}
