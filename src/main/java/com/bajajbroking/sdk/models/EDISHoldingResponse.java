package com.bajajbroking.sdk.models;

import java.util.List;

/**
 * Represents the response for EDIS (Electronic Delivery Instruction Slip) holding details.
 * It includes both authorised and unauthorised holdings along with the depository participant ID.
 */
public class EDISHoldingResponse {

    /**
     * Depository Participant (DP) ID linked to the investor.
     */
    private String dpId;

    /**
     * List of holdings authorized for EDIS transactions.
     */
    private List<EDISHolding> authorisedHolding;

    /**
     * List of holdings not yet authorized for EDIS transactions.
     */
    private List<EDISHolding> unauthorisedHolding;

    /**
     * Gets the Depository Participant ID.
     * @return dpId the DP ID
     */
    public String getDpId() {
        return dpId;
    }

    /**
     * Sets the Depository Participant ID.
     * @param dpId the DP ID to set
     */
    public void setDpId(String dpId) {
        this.dpId = dpId;
    }

    /**
     * Gets the list of authorised holdings.
     * @return list of authorised holdings
     */
    public List<EDISHolding> getAuthorisedHolding() {
        return authorisedHolding;
    }

    /**
     * Sets the list of authorised holdings.
     * @param authorisedHolding list of authorised holdings to set
     */
    public void setAuthorisedHolding(List<EDISHolding> authorisedHolding) {
        this.authorisedHolding = authorisedHolding;
    }

    /**
     * Gets the list of unauthorised holdings.
     * @return list of unauthorised holdings
     */
    public List<EDISHolding> getUnauthorisedHolding() {
        return unauthorisedHolding;
    }

    /**
     * Sets the list of unauthorised holdings.
     * @param unauthorisedHolding list of unauthorised holdings to set
     */
    public void setUnauthorisedHolding(List<EDISHolding> unauthorisedHolding) {
        this.unauthorisedHolding = unauthorisedHolding;
    }
}
