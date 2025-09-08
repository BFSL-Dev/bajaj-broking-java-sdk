package com.bajajbroking.sdk;

import com.bajajbroking.sdk.config.SDKConfig;
import com.bajajbroking.sdk.http.RequestHandler;
import com.bajajbroking.sdk.http.SessionExpiryHook;
import com.bajajbroking.sdk.http.exceptions.BajajBrokingException;
import com.bajajbroking.sdk.models.*;
import com.google.gson.*;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.lang.reflect.Type;
import java.net.Proxy;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Offers all the functionality like placing order, portfolio holding, orderbook, tradebook,positions, fetch market snap quote.
 */
public class BajajBrokingSDKClient {

    public static SessionExpiryHook sessionExpiryHook = null;
    public static boolean ENABLE_LOGGING = false;
    private Proxy proxy = null;
    private String clientID;
    private String clientSecret;
    private String accessToken;
    private String refreshToken;
    private RouterManager routes = new RouterManager();
    private String userId;
    private Gson gson;
    private RequestHandler requestHandler;
    private SDKConfig config;

    /**
    * Initializes the SDK client with the provided configuration.
    *
    * @param config SDKConfig containing credentials and environment details
    */
    public BajajBrokingSDKClient(SDKConfig config) {
        this(config,null);
    }
    /**
    * Initializes the SDK client with the provided configuration with Proxy
    *
    * @param config SDKConfig containing credentials and environment details
    * @param userProxy is the user defined proxy. Can be used only if a user chose to use the proxy.
    */
    public BajajBrokingSDKClient(SDKConfig config,Proxy userProxy) {
        if (config == null)
            throw new NullPointerException("SDKConfig is null");
        this.proxy = userProxy;
        this.config = config;
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(Date.class, new JsonDeserializer<Date>() {
            @Override
            public Date deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
                try {
                    SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    return format.parse(jsonElement.getAsString());
                } catch (ParseException e) {
                    return null;
                }
            }
        });
        gson = gsonBuilder.setDateFormat("yyyy-MM-dd HH:mm:ss").create();
        ENABLE_LOGGING = config.getLogging();
        requestHandler = new RequestHandler(proxy);
    }
    /** Registers callback for session error.
    * @param hook can be set to get callback when session is expired.
    * */
    public void setSessionExpiryHook(SessionExpiryHook hook){
        sessionExpiryHook = hook;
    }

    /**
    *  Returns Client ID of the App.
    * @return  String apiKey is returned.
    * @throws NullPointerException if _apiKey is not found.
    */
    public String getClientID() throws NullPointerException{
        if (clientID != null)
            return clientID;
        else
            throw new NullPointerException();
    }
    /**
    *  Returns Client Secret of the App.
    * @return  String Client Secret is returned.
    * @throws NullPointerException if ClientSecret is not found.
    */
    public String getClientSecret() throws NullPointerException{
        if (clientSecret != null)
            return clientSecret;
        else
            throw new NullPointerException();
    }
    /**
    * Returns accessToken.
    * @return String access_token is returned.
    * @throws NullPointerException if accessToken is null.
    */
    public String getAccessToken() throws NullPointerException{
        if(accessToken != null)
            return accessToken;
        else
            throw new NullPointerException();
    }
    /**
    * Set the accessToken received after a successful authentication.
    * @param accessToken is the access token received after sending request token and api secret.
    */
    public void setAccessToken(String accessToken){
        this.accessToken = accessToken;
    }

    /** Generate SSO Login URL which partner used to open Bajaj Broking SSO Page
     * @param redirectURL URL where partner want redirect back post user authentication on SSO Page
     * @param responseType This response type like "code".
     * @param state This value 1234
     * @return String loginUrl is returned. */
    public String getLoginURL(String redirectURL,String responseType, String state) throws NullPointerException {
        String url = routes.getAPIEndPoint(config.getBaseUrl(),"user.authorize");
        String authUrl = url
                .replace(":redirect_uri", redirectURL)
                .replace(":client_id", config.getClientId())
                .replace(":response_type", responseType)
                .replace(":state", state);
        return authUrl;
    }

    /**
     * Do the token exchange with the `code` obtained after the login flow,
     * and retrieve the `access_token` required for all subsequent requests.
     * @param code received from login process on redirect URL.
     * @param grantType use share by API Team example : authorization_code.
     * @return TokenSet is the user model which contains access token.
     * @throws BajajBrokingException is thrown for all Bajaj Broking API related errors.
     * @throws JSONException is thrown when there is exception while parsing response.
     * @throws IOException is thrown when there is connection error.
     */
    public TokenSet generateSession(String code, String grantType) throws BajajBrokingException, JSONException, IOException {
        // Create JSON params object needed to be sent to api.
        JSONObject request = new JSONObject();
        request.put("client_id", config.getClientId());
        // SECURITY: client_secret sent via POST body over HTTPS only.
        // Static scan false positive (OWASP A2 - Cryptographic Failures).
        // No header usage. No cleartext transmission risk.
        request.put("client_secret", config.getClientSecret());
        // SECURITY: password sent via POST body over HTTPS only.
        // Static scan false positive (OWASP A2 - Cryptographic Failures).
        // No header usage. No cleartext transmission risk.
        request.put("password", config.getClientSecret());
        request.put("grant_type", grantType);
        request.put("code", code);
        JSONObject response = requestHandler.postRequestJSON(routes.getAPIEndPoint(config.getBaseUrl(),"user.token"),request,null, this.config.getClientId(), accessToken);
        return  gson.fromJson(String.valueOf(response.get("data")), TokenSet.class);
    }

    /** Get the profile details of the use.
    * @return Profile is a POJO which contains profile related data.
    * @throws IOException is thrown when there is connection error.
    * @throws BajajBrokingException is thrown for all Bajaj Broking Open API related errors.*/
    public Profile getProfile() throws IOException, BajajBrokingException, JSONException {
        String url = routes.getAPIEndPoint(config.getBaseUrl(),"user.profile");
        JSONObject response = requestHandler.getRequest(url, config.getClientId(), accessToken);
        return gson.fromJson(String.valueOf(response.get("data")), Profile.class);
    }
    /** Get the funds details of the use.
    * @return Funds is a POJO which contains fund related data.
    * @throws IOException is thrown when there is connection error.
    * @throws BajajBrokingException is thrown for all Bajaj Broking Open API related errors.*/
    public Funds getFunds() throws IOException, BajajBrokingException, JSONException {
        String url = routes.getAPIEndPoint(config.getBaseUrl(),"user.funds");
        JSONObject response = requestHandler.getRequest(url, config.getClientId(), accessToken);
        return gson.fromJson(String.valueOf(response.get("data")), Funds.class);
    }

    /**
     * Places an order.
     *
     * @param orderRequest is OrderRequest param.
     * @param variety     variety="regular". Order variety can be amo, regular.
     * @return Order contains only orderId.
     * @throws BajajBrokingException is thrown for all Bajaj trade related errors.
     * @throws JSONException         is thrown when there is exception while parsing response.
     * @throws IOException           is thrown when there is connection error.
     */
    public Order placeOrder(OrderRequest orderRequest, String variety) throws BajajBrokingException, JSONException, IOException {
        String url = routes.getAPIEndPoint(config.getBaseUrl(),"orders.place").replace(":variety", variety);
        JSONObject requestJson = new JSONObject();
        if (orderRequest.getQuantity() != null)
            requestJson.put("qty", orderRequest.getQuantity());
        if (orderRequest.getExchange() != null)
            requestJson.put("exchange", orderRequest.getExchange());
        if (orderRequest.getBuySell() != null)
            requestJson.put("buy_sell",orderRequest.getBuySell());
        if (orderRequest.getOrderTag() != null)
            requestJson.put("order_tag", orderRequest.getOrderTag());
        if (orderRequest.getOrderType() != null)
            requestJson.put("order_type", orderRequest.getOrderType());
        if (orderRequest.getProduct() != null)
            requestJson.put("product", orderRequest.getProduct());
        if (orderRequest.getValidity() != null)
            requestJson.put("validity", orderRequest.getValidity());
        if (orderRequest.getSlPrice() != null)
            requestJson.put("sl_price", orderRequest.getSlPrice());
        if (orderRequest.getLimitPrice() != null)
            requestJson.put("limit_price", orderRequest.getLimitPrice());
        if (orderRequest.getAmo() != null)
            requestJson.put("amo", orderRequest.getAmo());
        if (orderRequest.getDiscQty() != null)
            requestJson.put("disc_qty", orderRequest.getDiscQty());
        if (orderRequest.getSymbol() != null)
            requestJson.put("symbol", orderRequest.getSymbol());
        JSONObject response =  requestHandler.postRequestJSON(url,requestJson,null, config.getClientId(), accessToken);
        return gson.fromJson(String.valueOf(response.get("data")), Order.class);
    }
    /**
     * Modify the order.
     *
     * @param orderRequest is OrderRequest param.
     * @param orderId which need to modify
     * @param exchange like BSE,NSE
     * @param variety variety="regular". Order variety can be amo, regular.
     * @return Order contains only orderId.
     * @throws BajajBrokingException is thrown for all Bajaj trade related errors.
     * @throws JSONException         is thrown when there is exception while parsing response.
     * @throws IOException           is thrown when there is connection error.
     */
    public Order modifyOrder(OrderRequest orderRequest, String orderId,String exchange, String variety) throws BajajBrokingException, JSONException, IOException {
        String url = routes.getAPIEndPoint(config.getBaseUrl(),"orders.modify").replace(":variety", variety).replace(":exchange", exchange).replace(":rms_order_id", orderId);
        JSONObject requestJson = new JSONObject();
        if (orderRequest.getQuantity() != null)
            requestJson.put("qty", orderRequest.getQuantity());
        if (orderRequest.getOrderType() != null)
            requestJson.put("order_type", orderRequest.getOrderType());
        if (orderRequest.getValidity() != null)
            requestJson.put("validity", orderRequest.getValidity());
        if (orderRequest.getSlPrice() != null)
            requestJson.put("sl_price", orderRequest.getSlPrice());
        if (orderRequest.getLimitPrice() != null)
            requestJson.put("limit_price", orderRequest.getLimitPrice());
        if (orderRequest.getDiscQty() != null)
            requestJson.put("disc_qty", orderRequest.getDiscQty());
        JSONObject response =  requestHandler.putRequestJSON(url,requestJson,null, config.getClientId(), accessToken);
        return gson.fromJson(String.valueOf(response.get("data")), Order.class);
    }

    /**
     * Cancels an order.
     * @param orderId order id of the order to be cancelled.
     * @param exchange exchange e.g. BSE,NSE
     * @param variety [variety="regular"]. Order variety can be amo, regular.
     * @return Order object contains only orderId.
     * @throws BajajBrokingException is thrown for all Bajaj trade related errors.
     * @throws JSONException is thrown when there is exception while parsing response.
     * @throws IOException is thrown when there is connection error.
     */
    public Order cancelOrder(String orderId,String exchange, String variety) throws BajajBrokingException, JSONException, IOException {
        String url = routes.getAPIEndPoint(config.getBaseUrl(),"orders.cancel").replace(":variety", variety).replace(":exchange", exchange).replace(":rms_order_id", orderId);
        JSONObject response = requestHandler.deleteRequest(url, null, config.getClientId(), accessToken);
        return gson.fromJson(String.valueOf(response.get("data")), Order.class);
    }

    /**
     * Fetches collection of orders from the orderbook.
     *
     * @return List of orders.
     * @throws BajajBrokingException is thrown for all Bajaj trade related errors.
     * @throws JSONException         is thrown when there is exception while parsing response.
     * @throws IOException           is thrown when there is connection error.
     */
    public List<Order> getOrderBook() throws BajajBrokingException, JSONException, IOException {
        String url = routes.getAPIEndPoint(config.getBaseUrl(), "orders.orderbook");
        JSONObject response = requestHandler.getRequest(url, config.getClientId(), accessToken);
        Order[] orders = gson.fromJson(String.valueOf(response.get("data")), Order[].class);
        return orders != null ? Arrays.asList(orders):Collections.emptyList();
    }
    /**
     * Fetches orders info for input order ID.
     *
     * @return Order.
     * @throws BajajBrokingException is thrown for all Bajaj trade related errors.
     * @throws JSONException         is thrown when there is exception while parsing response.
     * @throws IOException           is thrown when there is connection error.
     */
    public Order getOrderInfo(String orderId) throws BajajBrokingException, JSONException, IOException {
        String url = routes.getAPIEndPoint(config.getBaseUrl(), "orders.info").replace(":rms_order_id", orderId);
        JSONObject response = requestHandler.getRequest(url, config.getClientId(), accessToken);
        Order[] orderCompleteTrail = gson.fromJson(String.valueOf(response.get("data")), Order[].class);
        List<Order> orderTrail = orderCompleteTrail != null ? Arrays.asList(orderCompleteTrail) : Collections.emptyList();
        if(orderTrail != null && orderTrail.size() > 0) {
            return orderTrail.get(0);
        }else {
            return null;
        }
    }
    /**
     * Retrieves list of trades executed.
     *
     * @return List of trades.
     * @throws BajajBrokingException is thrown for all Bajaj trade related errors.
     * @throws JSONException         is thrown when there is exception while parsing response.
     * @throws IOException           is thrown when there is connection error.
     */
    public List<Trade> getTradeBooks() throws BajajBrokingException, JSONException, IOException {
        String url = routes.getAPIEndPoint(config.getBaseUrl(), "orders.tradebook");
        JSONObject response = requestHandler.getRequest(url, config.getClientId(), accessToken);
        Trade[] trades = gson.fromJson(String.valueOf(response.get("data")), Trade[].class);
        return trades != null ? Arrays.asList(trades):Collections.emptyList();
    }

    /**
     * Retrieves historical data for an instrument.
     * @param chartRequest object of ChartRequest
     *  from : "yyyy-mm-dd" for fetching candles between days and "yyyy-mm-dd hh:mm:ss" for fetching candles between timestamps.
     *  to: "yyyy-mm-dd" for fetching candles between days and "yyyy-mm-dd hh:mm:ss" for fetching candles between timestamps.
     *  interval:   can be minute:"1", "2", "5", "10", "15", "30", "60", "120", "180", "240" or Long term: D, W, M, Q, H, Y
     *  token:is instruments token.
     *  exchId exchange id 0
     * @return ChartData object which contains list of historical data termed .
     * @throws BajajBrokingException is thrown for all Bajaj trade related errors.
     * @throws IOException           is thrown when there is connection related error.
     */
    public ChartData getChartData(ChartRequest chartRequest) throws BajajBrokingException, IOException, JSONException {
        String url = routes.getAPIEndPoint(config.getBaseUrl(),"market.chart");
        JSONObject requestJson = new JSONObject();
        if (chartRequest.getExchId() != null)
            requestJson.put("exchId", chartRequest.getExchId());
        if (chartRequest.getTokenSymbol() != null)
            requestJson.put("token_symbol", chartRequest.getTokenSymbol());
        if (chartRequest.getFromDate() != null)
            requestJson.put("fromDate",chartRequest.getFromDate());
        if (chartRequest.getToDate() != null)
            requestJson.put("toDate", chartRequest.getToDate());
        if (chartRequest.getInterval() != null)
            requestJson.put("interval", chartRequest.getInterval());
        JSONObject response =  requestHandler.postRequestJSON(url,requestJson,null, config.getClientId(), accessToken);
        return gson.fromJson(String.valueOf(response.get("data")), ChartData.class);
    }
    /**
     * Retrieves quote and market depth for an instrument
     * @param exchangeToken is the of symbol token. For example {0_11536}
     * @return MarketQuote Object.
     * @throws BajajBrokingException is thrown for all Bajaj trade related errors.
     * @throws JSONException is thrown when there is exception while parsing response.
     * @throws IOException is thrown when there is connection related error.
     */
    public List<MarketQuote> getMarketQuote(String exchangeToken) throws BajajBrokingException, JSONException, IOException {
        String url = routes.getAPIEndPoint(config.getBaseUrl(), "market.quote").replace(":exchangeToken", exchangeToken);
        JSONObject response = requestHandler.getRequest(url, config.getClientId(), accessToken);
        return Arrays.asList(gson.fromJson(String.valueOf(response.get("data")), MarketQuote[].class));
    }

    /**
     * Retrieves the list of positions.
     *
     * @return List of positions.
     * @throws BajajBrokingException is thrown for all Bajaj trade related errors.
     * @throws JSONException         is thrown when there is exception while parsing response.
     * @throws IOException           is thrown when there is connection error.
     */
    public List<Position> getPositions() throws BajajBrokingException, JSONException, IOException {
        String url = routes.getAPIEndPoint(config.getBaseUrl(), "portfolio.positions");
        JSONObject response = requestHandler.getRequest(url, config.getClientId(), accessToken);
        Position[] positions = gson.fromJson(String.valueOf(response.get("data")), Position[].class);
        return positions != null ? Arrays.asList(positions):Collections.emptyList();
    }

    /**
     * Retrieves the list of holdings.
     *
     * @return List of holdings.
     * @throws BajajBrokingException is thrown for all Bajaj trade related errors.
     * @throws JSONException         is thrown when there is exception while parsing response.
     * @throws IOException           is thrown when there is connection error.
     */
    public List<Holding> getHoldings() throws BajajBrokingException, JSONException, IOException {
        String url = routes.getAPIEndPoint(config.getBaseUrl(), "portfolio.holdings");
        JSONObject response = requestHandler.getRequest(url, config.getClientId(), accessToken);
        Holding[] holdings = gson.fromJson(String.valueOf(response.get("data")), Holding[].class);
        return holdings != null ? Arrays.asList(holdings):Collections.emptyList();

    }
    /**
     * Retrieves All Watchlist and it's holdings
     * @return Watchlist Object.
     * @throws BajajBrokingException is thrown for all Bajaj trade related errors.
     * @throws JSONException is thrown when there is exception while parsing response.
     * @throws IOException is thrown when there is connection related error.
     */
    public Watchlist getAllWatchList() throws BajajBrokingException, JSONException, IOException {
        String url = routes.getAPIEndPoint(config.getBaseUrl(), "watchlist.getall");
        JSONObject response = requestHandler.getRequest(url, config.getClientId(), accessToken);
        return gson.fromJson(String.valueOf(response.get("data")), Watchlist.class);
    }
    /**
     * Retrieves Specific Watchlist based on watchlist id and it's holdings
     * @param wlId is the of customer watchlist id
     * @return Watchlist Object.
     * @throws BajajBrokingException is thrown for all Bajaj trade related errors.
     * @throws JSONException is thrown when there is exception while parsing response.
     * @throws IOException is thrown when there is connection related error.
     */
    public Watchlist getWatchList(String wlId) throws BajajBrokingException, JSONException, IOException {
        String url = routes.getAPIEndPoint(config.getBaseUrl(), "watchlist.get").replace(":wlId", wlId);
        JSONObject response = requestHandler.getRequest(url, config.getClientId(), accessToken);
        return gson.fromJson(String.valueOf(response.get("data")), Watchlist.class);
    }
    /**
     * Update Watchlist Add the script
     * @param wlId is the of customer watchlist id
     * @param  updatewlrequest  Object of UpdateWatchlistRequest.Note: In wlData you need to send existing script+New additional script
     * @return Watchlist Object.
     * @throws BajajBrokingException is thrown for all Bajaj trade related errors.
     * @throws JSONException is thrown when there is exception while parsing response.
     * @throws IOException is thrown when there is connection related error.
     */
    public Watchlist updateWatchList(String wlId,UpdateWatchlistRequest updatewlrequest) throws BajajBrokingException, JSONException, IOException {
        String url = routes.getAPIEndPoint(config.getBaseUrl(), "watchlist.update").replace(":wlId", wlId);
        JSONObject requestJson = new JSONObject();
        if (updatewlrequest.getWlName() != null)
            requestJson.put("wlName", updatewlrequest.getWlName());
        if (updatewlrequest.getWlId() != 0)
            requestJson.put("wlId", updatewlrequest.getWlId());
        if (updatewlrequest.getWlData() != null)
            requestJson.put("wlData",updatewlrequest.getWlData());
        JSONObject response = requestHandler.putRequestJSON(url, requestJson,null,config.getClientId(), accessToken);
        return gson.fromJson(String.valueOf(response.get("data")), Watchlist.class);
    }
    /**
     * Rename Watchlist Add the script
     * @param wlId is the of customer watchlist id
     * @param  updatewlrequest  Object of UpdateWatchlistRequest
     * @return String Object with Message.
     * @throws BajajBrokingException is thrown for all Bajaj trade related errors.
     * @throws JSONException is thrown when there is exception while parsing response.
     * @throws IOException is thrown when there is connection related error.
     */
    public String renameWatchList(String wlId,UpdateWatchlistRequest updatewlrequest) throws BajajBrokingException, JSONException, IOException {
        String url = routes.getAPIEndPoint(config.getBaseUrl(), "watchlist.rename").replace(":wlId", wlId);
        JSONObject requestJson = new JSONObject();
        if (updatewlrequest.getWlName() != null)
            requestJson.put("wlName", updatewlrequest.getWlName());
        if (updatewlrequest.getWlId() != 0)
            requestJson.put("wlId", updatewlrequest.getWlId());
        if (updatewlrequest.getWlData() != null)
            requestJson.put("wlData",updatewlrequest.getWlData());
        JSONObject response = requestHandler.postRequestJSON(url, requestJson,null,config.getClientId(), accessToken);
        return gson.fromJson(String.valueOf(response.get("data")), String.class);
    }
    /**
     * Retrieves EDIS holdings
     * @return EDISHoldingResponse Object with authorized and unauthorized holdings.
     * @throws BajajBrokingException is thrown for all Bajaj trade related errors.
     * @throws JSONException is thrown when there is exception while parsing response.
     * @throws IOException is thrown when there is connection related error.
     */
    public EDISHoldingResponse getEdisHoldings() throws BajajBrokingException, JSONException, IOException {
        String url = routes.getAPIEndPoint(config.getBaseUrl(), "edis.request");
        JSONObject response = requestHandler.getRequest(url, config.getClientId(), accessToken);
        return gson.fromJson(String.valueOf(response.get("data")), EDISHoldingResponse.class);
    }
    /**
     * EDIS Post un-authorized holdings
     * @return EdisRedirectResponse Object with Redirection details
     * @throws BajajBrokingException is thrown for all Bajaj trade related errors.
     * @throws JSONException is thrown when there is exception while parsing response.
     * @throws IOException is thrown when there is connection related error.
     */
    public EDISRedirectResponse postedisUnAuthorizedHoldings(EDISHoldingResponse edisUnAuthorizedHolding) throws BajajBrokingException, JSONException, IOException {
        String url = routes.getAPIEndPoint(config.getBaseUrl(), "edis.request");
        JSONObject requestJson = new JSONObject();
        if (edisUnAuthorizedHolding.getDpId() != null)
            requestJson.put("dpId", edisUnAuthorizedHolding.getDpId());
        if (edisUnAuthorizedHolding.getUnauthorisedHolding() != null) {
            JSONArray listOfUnAuthorized = new JSONArray();
            List<EDISHolding> edisHoldings = edisUnAuthorizedHolding.getUnauthorisedHolding();
            for(EDISHolding holding : edisHoldings){
                JSONObject jsonHolding = new JSONObject();
                jsonHolding.put("isin",holding.getIsin());
                jsonHolding.put("symbol",holding.getSymbol());
                jsonHolding.put("qty",holding.getQty());
                jsonHolding.put("settlementDate",holding.getSettlementDate());
                listOfUnAuthorized.put(jsonHolding);
            }
            requestJson.put("unauthorisedHolding", listOfUnAuthorized);
        }
        JSONObject response = requestHandler.postRequestJSON(url, requestJson,null,config.getClientId(), accessToken);
        return gson.fromJson(String.valueOf(response.get("data")), EDISRedirectResponse.class);
    }
    /**
     * Verify Edis
     * @return HTML Body Form Post in String format
     * @throws BajajBrokingException is thrown for all Bajaj trade related errors.
     * @throws JSONException is thrown when there is exception while parsing response.
     * @throws IOException is thrown when there is connection related error.
     */
    public String verifyEdis(List<EDISRedirectParam> listOfRedirectParam) throws BajajBrokingException, JSONException, IOException {
        String url = routes.getAPIEndPoint(config.getBaseUrl(), "edis.verify");
        JSONObject requestJson = new JSONObject();
        for(EDISRedirectParam param : listOfRedirectParam){
            if (param.getKey() != null && param.getKey().equalsIgnoreCase("msg") && param.getValue() != null){
                requestJson.put("msg", param.getValue());
            }else if (param.getKey() != null && param.getKey().equalsIgnoreCase("ReferenceNumber") && param.getValue() != null){
                requestJson.put("ReferenceNumber", param.getValue());
            }
        }
        String response = requestHandler.postRequestJSONHTMLResponse(url, requestJson,config.getClientId(), accessToken);
        return response;
    }

    /**
     * Generate TPIN
     * @return String Object with Message.
     * @throws BajajBrokingException is thrown for all Bajaj trade related errors.
     * @throws JSONException is thrown when there is exception while parsing response.
     * @throws IOException is thrown when there is connection related error.
     */
    public String generateTPIN() throws BajajBrokingException, JSONException, IOException {
        String url = routes.getAPIEndPoint(config.getBaseUrl(), "edis.gentpin");
        JSONObject response = requestHandler.getRequest(url, config.getClientId(), accessToken);
        return gson.fromJson(String.valueOf(response.get("data")), String.class);
    }
}