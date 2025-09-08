package com.bajajbroking.sdk.utils;

/**
 * Contains all the Strings that are being used in the Bajaj Broking SDK.
 */
public class Constants {
    /**SDK Version*/
    public static final String SDK_VERSION = "1.0";

    /** Product types. */
    public static final String PRODUCT_CASH_AND_CARRY = "D";
    public static final String PRODUCT_NORMAL_MARGIN = "N";
    public static final String PRODUCT_INTRADAY = "I";
    public static final String PRODUCT_MARGIN_TRADE_FUND = "M";

    /** Order types. */
    public static final String ORDER_TYPE_MARKET = "RL-M";
    public static final String ORDER_TYPE_LIMIT = "RL";
    public static final String ORDER_TYPE_SL = "SL";


    /** Variety types. */
    public static final String VARIETY_REGULAR = "regular";
    public static final String VARIETY_AMO = "amo";

    /** Transaction types. */
    public static final String TRANSACTION_TYPE_BUY = "BUY";
    public static final String TRANSACTION_TYPE_SELL = "SELL";

    /** Validity types. */
    public static final String VALIDITY_DAY = "DAY";
    public static final String VALIDITY_IOC = "IOC";

    /** AMO OR NON-AMO Order */
    public static final String AMO = "Yes";
    public static final String NONAMO = "No";

    /** Exchanges. */
    public static final String EXCHANGE_NSE = "NSE";
    public static final String EXCHANGE_BSE = "BSE";
    public static final String EXCHANGE_NFO = "NSE-FO";

    /*These are commonly used order statuses but there are many other order statuses.
    * Some of the statuses are only intermediate. */
    public static final String ORDER_CANCELLED = "CANCELLED";
    public static final String ORDER_REJECTED = "REJECTED";
    public static final String ORDER_COMPLETE = "COMPLETE";
    public static final String ORDER_OPEN = "OPEN";
    public static final String ORDER_LAPSED = "LAPSED";
    public static final String ORDER_TRIGGER_PENDING = "TRIGGER PENDING";

    /** Chart Interval Values **/
    public static final String CHART_INTERVAL_1MINUTE = "1";
    public static final String CHART_INTERVAL_2MINUTE = "2";
    public static final String CHART_INTERVAL_5MINUTE = "5";
    public static final String CHART_INTERVAL_10MINUTE = "10";
    public static final String CHART_INTERVAL_15MINUTE = "15";
    public static final String CHART_INTERVAL_30MINUTE = "30";
    public static final String CHART_INTERVAL_60MINUTE = "60";
    public static final String CHART_INTERVAL_120MINUTE = "120";
    public static final String CHART_INTERVAL_180MINUTE = "180";
    public static final String CHART_INTERVAL_240MINUTE = "240";
    public static final String CHART_INTERVAL_DAY = "D";
    public static final String CHART_INTERVAL_WEEK = "W";
    public static final String CHART_INTERVAL_MONTH = "M";
    public static final String CHART_INTERVAL_QUATERLY = "Q";
    public static final String CHART_INTERVAL_HALFYEARLY = "H";
    public static final String CHART_INTERVAL_YEARLY = "Y";

    public static final String WSPRODUCTIONURL = "wss://feed.bajajfinservsecurities.in/ws/interactiveFeed?access_token=:access_token";
}
