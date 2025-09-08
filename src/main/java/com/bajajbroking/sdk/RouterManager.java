package com.bajajbroking.sdk;

import java.util.HashMap;
import java.util.Map;

/**
 * Generates endpoints for all api calls.
 *
 * Here all the routes are translated into a Java Map.
 *
 */
public class RouterManager {

    public Map<String, String> routes;
        // Initialize all routes,
        public RouterManager(){
            routes = new HashMap<String, String>();
            routes.put("user.authorize", "/user/authorize?redirect_uri=:redirect_uri&client_id=:client_id&response_type=:response_type&state=:state");
            routes.put("user.token", "/user/token");
            routes.put("user.profile", "/user/userProfile");
            routes.put("user.funds", "/reports/funds");
            routes.put("user.logout", "/user/logout");
            routes.put("portfolio.positions", "/reports/netPositions");
            routes.put("portfolio.holdings", "/reports/holdings");
            routes.put("market.quote", "/market/quote?exchid_token=:exchangeToken");
            routes.put("market.chart", "/charts/getChartData");
            routes.put("orders.info", "/reports/orderbook/:rms_order_id");
            routes.put("orders.place", "/orders/:variety");
            routes.put("orders.modify", "/orders/:variety/:exchange/:rms_order_id");
            routes.put("orders.cancel", "/orders/:variety/:exchange/:rms_order_id");
            routes.put("orders.tradebook", "/reports/tradebook");
            routes.put("orders.orderbook", "/reports/orderbook");
            routes.put("edis.request","/edis/EdisRequestWeb");
            routes.put("edis.verify","/edis/VerifyEdis");
            routes.put("edis.gentpin","/edis/GenerateTPIN");
            routes.put("watchlist.getall","/Watchlist/");
            routes.put("watchlist.get","/Watchlist/?wlId=:wlId");
            routes.put("watchlist.update","/Watchlist/Update?wlId=:wlId");
            routes.put("watchlist.rename","/Watchlist/Rename?wlId=:wlId");
            routes.put("websocket.feeds","/openFeed?access_token=:access_token");

    }

    public String getAPIEndPoint(String baseUrl, String key){
             return baseUrl + routes.get(key);
    }
    public String getWsuri(String streambaseURL,String key){  return streambaseURL + routes.get(key); }

}
