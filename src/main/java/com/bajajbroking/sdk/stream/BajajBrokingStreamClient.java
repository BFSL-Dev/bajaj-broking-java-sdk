package com.bajajbroking.sdk.stream;

import com.bajajbroking.sdk.RouterManager;
import com.bajajbroking.sdk.config.SDKConfig;
import com.google.gson.JsonObject;
import com.neovisionaries.ws.client.*;
import java.io.IOException;
import java.util.function.Consumer;

/**
 * WebSocket client for Bajaj Broking streaming feeds.
 *
 * This class handles:
 * - Establishing a WebSocket connection with the Bajaj Broking stream server.
 * - Sending subscription messages.
 * - Receiving real-time feed messages.
 * - Listening to WebSocket lifecycle events like connection, disconnection, errors.
 *
 * Usage Scenario:
 * 1. Create SDKConfig with credentials and environment.
 * 2. Provide the access token (retrieved via SSO login flow).
 * 3. Instantiate BajajBrokingStreamClient.
 * 4. Set required listeners.
 * 5. Connect and subscribe to tokens for real-time feeds.
 */
public class BajajBrokingStreamClient {

    private final WebSocket ws;
    private Consumer<String> onMessageListener;
    private Runnable onConnectedListener;
    private Runnable onDisconnectedListener;
    private Consumer<Exception> onErrorListener;

    /**
     * Initializes the WebSocket client for streaming.
     *
     * @param accessToken Valid access token from SSO flow
     * @param config SDK configuration object with environment, clientId, etc.
     */
    public BajajBrokingStreamClient(String accessToken, SDKConfig config) {
        try {
            String wsUri = new RouterManager().getWsuri(config.getStreamUrl(), "websocket.feeds")
                    .replace(":access_token", accessToken);
            if(config.getLogging()) {
                System.out.println("WSS URL : " + wsUri);
            }
            this.ws = new WebSocketFactory()
                    .createSocket(wsUri)
                    .addListener(new WebSocketAdapter() {
                        @Override
                        public void onConnected(WebSocket websocket, java.util.Map<String, java.util.List<String>> headers) {
                            if (onConnectedListener != null) onConnectedListener.run();
                        }

                        @Override
                        public void onTextMessage(WebSocket websocket, String message) {
                            if (onMessageListener != null) onMessageListener.accept(message);
                        }

                        @Override
                        public void onDisconnected(WebSocket websocket,
                                                   WebSocketFrame serverCloseFrame,
                                                   WebSocketFrame clientCloseFrame,
                                                   boolean closedByServer) {
                            if (onDisconnectedListener != null) onDisconnectedListener.run();
                        }

                        @Override
                        public void onError(WebSocket websocket, WebSocketException cause) {
                            if (onErrorListener != null) onErrorListener.accept(cause);
                        }
                    });
        } catch (IOException e) {
            throw new RuntimeException("Unable to create WebSocket", e);
        }
    }

    /**
     * Connect to the WebSocket stream.
     */
    public void connect() throws IOException, WebSocketException {
        ws.connect();
    }

    /**
     * Disconnect from the WebSocket stream.
     */
    public void disconnect() {
        ws.disconnect();
    }

    /**
     * Send a raw JSON message to the WebSocket server.
     *
     * @param message JSON string message
     */
    public void sendMessage(String message) {
        ws.sendText(message);
    }

    /**
     * Set a callback listener to receive feed messages.
     *
     * @param listener Consumer to handle each incoming text message
     */
    public void setOnMessageListener(Consumer<String> listener) {
        this.onMessageListener = listener;
    }

    /**
     * Set a callback when the WebSocket connection is successfully established.
     *
     * @param listener Runnable to execute upon connection
     */
    public void setOnConnectedListener(Runnable listener) {
        this.onConnectedListener = listener;
    }

    /**
     * Set a callback when the WebSocket connection is disconnected.
     *
     * @param listener Runnable to execute upon disconnection
     */
    public void setOnDisconnectedListener(Runnable listener) {
        this.onDisconnectedListener = listener;
    }

    /**
     * Set a callback for handling WebSocket errors.
     *
     * @param listener Consumer to process exception during streaming
     */
    public void setOnErrorListener(Consumer<Exception> listener) {
        this.onErrorListener = listener;
    }

    /**
     * Subscribe to a specific instrument on exchange for real-time feeds.
     *
     * @param exchId Exchange ID (e.g., 0 for NSE,2 for BSE)
     * @param token Token of the instrument to subscribe to
     */
    public void subscribe(int exchId, int token) {
        JsonObject payload = new JsonObject();
        payload.addProperty("OperationType", "SUBSCRIBE");
        payload.addProperty("ExchId", exchId);
        payload.addProperty("Token", token);

        if (this.ws != null && this.ws.isOpen()) {
            this.ws.sendText(payload.toString());
        }
    }
}
