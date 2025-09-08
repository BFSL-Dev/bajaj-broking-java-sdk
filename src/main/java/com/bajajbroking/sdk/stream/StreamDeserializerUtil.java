package com.bajajbroking.sdk.stream;

import com.bajajbroking.sdk.stream.models.*;
import com.google.gson.Gson;
import org.json.JSONObject;

/**
 * Utility class for deserializing streaming JSON messages into specific record types.
 * <p>
 * This utility inspects the "RecordType" field within the incoming JSON string and
 * converts it into the corresponding {@link StreamRecord} implementation.
 * </p>
 */
public class StreamDeserializerUtil {

    /**
     * Gson instance used for JSON deserialization.
     */
    private static final Gson gson = new Gson();

    /**
     * Deserializes a JSON string into the appropriate {@link StreamRecord} implementation
     * based on the value of the "RecordType" field.
     *
     * @param jsonText The JSON string containing a streaming record.
     * @return A deserialized {@link StreamRecord} implementation, or {@code null} if the type is unsupported.
     */
    public static StreamRecord deserializeRecord(String jsonText) {
        JSONObject jsonObject = new JSONObject(jsonText);
        String recordType = jsonObject.optString("RecordType");

        switch (recordType) {
            case "LTP":
                return gson.fromJson(jsonText, LTPRecord.class);
            case "OHLC":
                return gson.fromJson(jsonText, OHLCRecord.class);
            case "Ckt":
                return gson.fromJson(jsonText, CktRecord.class);
            case "BIDASK1":
                return gson.fromJson(jsonText, BidAskRecord.class);
            case "INDEX":
                return gson.fromJson(jsonText, IndexRecord.class);
            default:
                return null; // Unknown or unsupported RecordType
        }
    }
}

