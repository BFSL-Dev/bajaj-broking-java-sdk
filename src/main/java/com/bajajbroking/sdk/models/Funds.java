package com.bajajbroking.sdk.models;

import com.google.gson.annotations.SerializedName;

/**
 * A wrapper for funds response.
 */
public class Funds {

    @SerializedName("available")
    private double available;
    @SerializedName("buypwr")
    private double buypwr;
    @SerializedName("cashAvailable")
    private double cashAvailable;
    @SerializedName("marginUtilized")
    private double marginUtilized;
    @SerializedName("openBalance")
    private double openBalance;
    @SerializedName("payIn")
    private double payIn;
    @SerializedName("realizedPNL")
    private double realizedPNL;
    @SerializedName("unRealizedPNL")
    private double unRealizedPNL;
    /**
     * Retrieves the total available balance in the user's trading account.
     * This includes both cash and margin and can be utilized for trading or investments.
     *
     * @return Total available balance (cash + margin)
     */
    public double getAvailable() {
        return available;
    }

    /**
     * Retrieves the available buy power based on the user's current balance and margin limits.
     * This represents the maximum value of securities that the user can purchase.
     *
     * @return Buy power available for placing orders
     */
    public double getBuypwr() {
        return buypwr;
    }

    /**
     * Retrieves the actual cash available in the user's account, excluding any margin.
     * This reflects the liquid funds that can be immediately withdrawn or used for transactions.
     *
     * @return Cash available in the account
     */
    public double getCashAvailable() {
        return cashAvailable;
    }

    /**
     * Retrieves the total margin utilized by the user for current open positions and orders.
     * This helps in monitoring leverage and margin exposure.
     *
     * @return Margin amount currently utilized
     */
    public double getMarginUtilized() {
        return marginUtilized;
    }

    /**
     * Retrieves the opening balance of the trading account at the start of the trading day.
     * This includes the balance carried forward from the previous day.
     *
     * @return Account's opening balance for the day
     */
    public double getOpenBalance() {
        return openBalance;
    }

    /**
     * Retrieves the amount of funds deposited (pay-in) by the user on the current trading day.
     * This indicates intraday fund inflow into the account.
     *
     * @return Pay-in amount added during the trading day
     */
    public double getPayIn() {
        return payIn;
    }

    /**
     * Retrieves the realized profit or loss from closed positions.
     * This value is settled and directly affects the cash balance.
     *
     * @return Realized Profit & Loss
     */
    public double getRealizedPNL() {
        return realizedPNL;
    }

    /**
     * Retrieves the unrealized profit or loss from currently open positions.
     * This is a notional value and changes in real-time based on market fluctuations.
     *
     * @return Unrealized Profit & Loss
     */
    public double getUnRealizedPNL() {
        return unRealizedPNL;
    }
}
