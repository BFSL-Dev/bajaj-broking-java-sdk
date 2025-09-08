package com.bajajbroking.sdk.stream.models;

/**
 * Represents BIDASK1 level market depth record received from the Bajaj Broking stream.
 */
public class BidAskRecord implements StreamRecord {

    /**
     * Best bid price.
     */
    private double BidPrice;

    /**
     * Best bid quantity.
     */
    private int BidQty;

    /**
     * Number of bid orders at best price.
     */
    private int BidOrder;

    /**
     * Best offer price.
     */
    private double OfferPrice;

    /**
     * Best offer quantity.
     */
    private int OfferQty;

    /**
     * Number of offer orders at best price.
     */
    private int OfferOrder;

    /**
     * Exchange ID (e.g., NSE).
     */
    private String ExchId;

    /**
     * Token of the instrument.
     */
    private int Token;

    /**
     * Time the record was generated.
     */
    private String RecordTime;

    /**
     * Type of the record.
     */
    private String RecordType;

    /**
     * Gets the best bid price.
     * @return bid price
     */
    public double getBidPrice() {
        return BidPrice;
    }

    /**
     * Gets the best bid quantity.
     * @return bid quantity
     */
    public int getBidQty() {
        return BidQty;
    }

    /**
     * Gets the number of bid orders.
     * @return bid order count
     */
    public int getBidOrder() {
        return BidOrder;
    }

    /**
     * Gets the best offer price.
     * @return offer price
     */
    public double getOfferPrice() {
        return OfferPrice;
    }

    /**
     * Gets the best offer quantity.
     * @return offer quantity
     */
    public int getOfferQty() {
        return OfferQty;
    }

    /**
     * Gets the number of offer orders.
     * @return offer order count
     */
    public int getOfferOrder() {
        return OfferOrder;
    }

    /**
     * Gets the exchange ID.
     * @return exchange ID
     */
    public String getExchId() {
        return ExchId;
    }

    /**
     * Gets the token.
     * @return token
     */
    public int getToken() {
        return Token;
    }

    /**
     * Gets the record generation time.
     * @return record time
     */
    public String getRecordTime() {
        return RecordTime;
    }

    /**
     * Gets the record type.
     * @return record type
     */
    @Override
    public String getRecordType() {
        return RecordType;
    }
}
