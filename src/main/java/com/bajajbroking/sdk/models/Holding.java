package com.bajajbroking.sdk.models;
import com.google.gson.annotations.SerializedName;
/**
 * Represents a single holding in the user's portfolio.
 */
public class Holding {

    /** ISIN (International Securities Identification Number) of the instrument. */
    @SerializedName("isin")
    private String isin;

    /** Trading symbol of the instrument. */
    @SerializedName("symbol")
    private String symbol;

    /** Quantity of holdings. */
    @SerializedName("qty")
    private int quantity;

    /** Product type (e.g., DELIVERY). */
    @SerializedName("product")
    private String product;

    /** Average buy price of the instrument. */
    @SerializedName("avg_buy_price")
    private double avgBuyPrice;

    /** NSE security info (price details). */
    @SerializedName("nse_sec_info")
    private ExchangeSecurityInfo nseSecurityInfo;

    /** BSE security info (price details). */
    @SerializedName("bse_sec_info")
    private ExchangeSecurityInfo bseSecurityInfo;

    /**
     * Gets the ISIN code of the instrument.
     * @return ISIN code.
     */
    public String getIsin() {
        return isin;
    }

    /**
     * Sets the ISIN code of the instrument.
     * @param isin ISIN code.
     */
    public void setIsin(String isin) {
        this.isin = isin;
    }

    /**
     * Gets the trading symbol of the instrument.
     * @return Trading symbol.
     */
    public String getSymbol() {
        return symbol;
    }

    /**
     * Sets the trading symbol of the instrument.
     * @param symbol Trading symbol.
     */
    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    /**
     * Gets the quantity of holdings.
     * @return Quantity.
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity of holdings.
     * @param quantity Quantity.
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Gets the product type.
     * @return Product type.
     */
    public String getProduct() {
        return product;
    }

    /**
     * Sets the product type.
     * @param product Product type.
     */
    public void setProduct(String product) {
        this.product = product;
    }

    /**
     * Gets the average buy price.
     * @return Average buy price.
     */
    public double getAvgBuyPrice() {
        return avgBuyPrice;
    }

    /**
     * Sets the average buy price.
     * @param avgBuyPrice Average buy price.
     */
    public void setAvgBuyPrice(double avgBuyPrice) {
        this.avgBuyPrice = avgBuyPrice;
    }

    /**
     * Gets the NSE security information.
     * @return NSE security info.
     */
    public ExchangeSecurityInfo getNseSecurityInfo() {
        return nseSecurityInfo;
    }

    /**
     * Sets the NSE security information.
     * @param nseSecurityInfo NSE security info.
     */
    public void setNseSecurityInfo(ExchangeSecurityInfo nseSecurityInfo) {
        this.nseSecurityInfo = nseSecurityInfo;
    }

    /**
     * Gets the BSE security information.
     * @return BSE security info.
     */
    public ExchangeSecurityInfo getBseSecurityInfo() {
        return bseSecurityInfo;
    }

    /**
     * Sets the BSE security information.
     * @param bseSecurityInfo BSE security info.
     */
    public void setBseSecurityInfo(ExchangeSecurityInfo bseSecurityInfo) {
        this.bseSecurityInfo = bseSecurityInfo;
    }


}
