package com.bajajbroking.sdk.sample;

import com.bajajbroking.sdk.config.Environment;
import com.bajajbroking.sdk.config.SDKConfig;
import com.bajajbroking.sdk.stream.BajajBrokingStreamClient;
import com.bajajbroking.sdk.stream.StreamDeserializerUtil;
import com.bajajbroking.sdk.stream.models.*;
import com.neovisionaries.ws.client.WebSocketException;
import org.json.JSONArray;
import org.json.JSONException;

import java.io.IOException;

public class StreamingExampleUsage {

    public static void main(String[] args) {
        // ✅ Step 1: Prepare SDK configuration
        SDKConfig config = new SDKConfig("Your Client ID","Your Client Secrete", Environment.PRODUCTION,false);

        // ✅ Step 2: Set your valid access token received via SSO flow
        String accessToken = "YOUR-ACCESS-KEY";

        // ✅ Step 3: Initialize Stream Client
        BajajBrokingStreamClient streamClient = new BajajBrokingStreamClient(accessToken, config);

        // ✅ Step 4: Setup message listener
        streamClient.setOnMessageListener(message -> {
            System.out.println("Received Raw Feed Message: " + message);

            try {
                if (message.trim().startsWith("[")) {
                    JSONArray jsonArray = new JSONArray(message);
                    for (int i = 0; i < jsonArray.length(); i++) {
                        StreamRecord record = StreamDeserializerUtil.deserializeRecord(jsonArray.getString(i));
                        parseAndPrintRecord(record);
                    }
                } else {
                    StreamRecord record = StreamDeserializerUtil.deserializeRecord(message);
                    parseAndPrintRecord(record);
                }
            } catch (JSONException e) {
                System.err.println("Invalid JSON received: " + e.getMessage());
            }
        });

        streamClient.setOnConnectedListener(() -> {
            System.out.println("WebSocket connected.");
            // ✅ Step 5: Send a sample subscription request
            streamClient.subscribe(0,11536);
        });

        streamClient.setOnDisconnectedListener(() -> System.out.println("WebSocket disconnected."));
        streamClient.setOnErrorListener(e -> System.err.println("WebSocket error: " + e.getMessage()));

        // ✅ Step 6: Connect to the WebSocket stream
        try {
            streamClient.connect();
        } catch (IOException | WebSocketException e) {
            e.printStackTrace();
        }
    }

    private static void parseAndPrintRecord(StreamRecord record) {
        if (record instanceof LTPRecord) {
            LTPRecord ltp = (LTPRecord) record;
            System.out.println( "[LTP] LTP: " + ltp.getLTP() +
                    ", LTQ: " + ltp.getLTQ() +
                    ", ATP: " + ltp.getATP() +
                    ", Volume: " +ltp.getVolume() +
                    ", OI: " + ltp.getOI() +
                    ", ExchId: " + ltp.getExchId() +
                    ", Token: " + ltp.getToken() +
                    ", RecordTime: " + ltp.getRecordTime());
        }else if (record instanceof OHLCRecord) {
            OHLCRecord ohlc = (OHLCRecord) record;
            System.out.println("[OHLC] Open: " + ohlc.getOpen() +
                    ", High: " + ohlc.getHigh() +
                    ", Low: " + ohlc.getLow() +
                    ", Close: " + ohlc.getClose() +
                    ", PrevDayClose: " + ohlc.getPrevDayClose() +
                    ", ExchId: " + ohlc.getExchId() +
                    ", Token: " + ohlc.getToken() +
                    ", RecordTime: " + ohlc.getRecordTime());
        }else if (record instanceof CktRecord) {
            CktRecord ckt = (CktRecord) record;
            System.out.println("[Ckt] LCL: " + ckt.getLCL() +
                    ", UCL: " + ckt.getUCL() +
                    ", ExchId: " + ckt.getExchId() +
                    ", Token: " + ckt.getToken() +
                    ", RecordTime: " + ckt.getRecordTime());
        }else if (record instanceof BidAskRecord) {
            BidAskRecord bidask = (BidAskRecord) record;
            System.out.println("[BIDASK1] Bid: " + bidask.getBidPrice() +
                    " (Qty: " + bidask.getBidQty() + ") (Order: " + bidask.getBidOrder() + ")  | " +
                    " Offer: " + bidask.getOfferPrice() +
                    " (Qty: " + bidask.getOfferQty() + ") (Order: " + bidask.getOfferOrder() +
                    " ExchId: " + bidask.getExchId() +
                    " Token: " + bidask.getToken() +
                    " RecordTime: " + bidask.getRecordTime()
            );
        }else if (record instanceof IndexRecord) {
            IndexRecord index = (IndexRecord) record;
            System.out.println( "[INDEX] LTP: " + index.getLTP() +
                    ", PrevDayClose : " + index.getPrevDayClose() +
                    ", ExchId: " + index.getExchId() +
                    ", Token: " + index.getToken() +
                    ", RecordTime: " + index.getRecordTime()
            );
        }
    }
}
