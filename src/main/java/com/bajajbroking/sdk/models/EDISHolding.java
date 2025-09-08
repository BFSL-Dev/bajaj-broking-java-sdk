package com.bajajbroking.sdk.models;

/**
 * Represents an individual security holding under EDIS authorization.
 */
public class EDISHolding {

    /**
     * ISIN (International Securities Identification Number) of the instrument.
     */
    private String isin;

    /**
     * Trading symbol of the security.
     */
    private String symbol;

    /**
     * Quantity of the holding.
     */
    private int qty;

    /**
     * Settlement date of the holding in dd MMM yyyy format (e.g., "20 Jun 2025").
     */
    private String settlementDate;

    /**
     * Gets the ISIN of the holding.
     * @return ISIN string
     */
    public String getIsin() {
        return isin;
    }

    /**
     * Sets the ISIN of the holding.
     * @param isin ISIN to set
     */
    public void setIsin(String isin) {
        this.isin = isin;
    }

    /**
     * Gets the trading symbol.
     * @return trading symbol
     */
    public String getSymbol() {
        return symbol;
    }

    /**
     * Sets the trading symbol.
     * @param symbol trading symbol to set
     */
    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    /**
     * Gets the quantity of the holding.
     * @return quantity
     */
    public int getQty() {
        return qty;
    }

    /**
     * Sets the quantity of the holding.
     * @param qty quantity to set
     */
    public void setQty(int qty) {
        this.qty = qty;
    }

    /**
     * Gets the settlement date of the holding.
     * @return settlement date as a string
     */
    public String getSettlementDate() {
        return settlementDate;
    }

    /**
     * Sets the settlement date of the holding.
     * @param settlementDate settlement date to set
     */
    public void setSettlementDate(String settlementDate) {
        this.settlementDate = settlementDate;
    }
}

