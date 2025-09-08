<a href="https://bfsltrade.bajajfinservsecurities.in"><img src="https://bfsltrade.bajajfinservsecurities.in/assets/images/Bajaj_logo.svg" align="right" /></a>

# The Bajaj Broking API Java SDK client - v1.0.0
The official Java client for communicating with [Bajaj Broking APIs](https://apitrading.bajajbroking.in).

Bajaj Broking API SDK is the latest offering that makes it easy for you to set up your rule-based trading environment in minutes. Bajaj Broking API is a collection of REST-like HTTP APIs that provide access to several features needed to construct a full-featured stock market trading and investing platform. In addition to managing user portfolios and executing trades in real time for stocks, it also allows you to transmit real-time market data using WebSocket's.

[Bajaj Financial Securities Limited](https://bfsltrade.bajajfinservsecurities.in) (c) 2025.

---

## 📘 Documentation
- [API Docs](https://apitrading.bajajbroking.in)
- Java SDK Docs avaible in **apidocs** directory.

---

## 📦 Installation

### Option 1: JAR Download
- Build and Generate the SDK JAR from source using mvn package.
- Include it in your build path.

### Option 2: Maven
```xml
<dependency>
  <groupId>com.bajajbroking</groupId>
  <artifactId>sdk</artifactId>
  <version>1.0.0</version>
</dependency>
```

---

## 🚀 Getting Started

### 1. SDK Initialization & Authentication Flow

```java
✅ Step 1: Create SDK Configuration
- Set your Client ID and Secret obtained from Bajaj Broking
- Choose environment: PRODUCTION
- Enable debug logging if needed (useful during development)

SDKConfig sdkConfig = new SDKConfig("Your Client ID", "Your Client Secret", Environment.PRODUCTION, false);

✅ Step 2: Initialize SDK Client
        
BajajBrokingSDKClient bbsdkclient = new BajajBrokingSDKClient(sdkConfig);

✅ Optional: Configure proxy if your network requires it
// Proxy userProxy = new Proxy(...);
// BajajBrokingSDKClient bbsdkclient = new BajajBrokingSDKClient(sdkConfig, userProxy);

✅ Step 3: Setup session expiry callback
        
bbsdkclient.setSessionExpiryHook(() -> System.out.println("session expired"));

✅ Step 4: If access token is NOT available, use SSO flow
 - Redirect user to Bajaj SSO login page
 - Capture auth code from redirection URL
        
String loginURL = bbsdkclient.getLoginURL("https://your-redirect-url.com", "code", "custom_state");
System.out.println("Login URL: " + loginURL);

✅ Step 5: Exchange auth code for access token
        
TokenSet tokenset = bbsdkclient.generateSession("your_auth_code_here", "authorization_code");
String accessToken = tokenset.getAccessToken();

✅ Step 6: Set the access token for further API use
        
bbsdkclient.setAccessToken(accessToken);
System.out.println("Access Token : " + accessToken);
```

### ✅ Alternatively, if access token is already available:
```java
// Directly use the existing token (avoid regenerating each time)

 SDKConfig sdkConfig = new SDKConfig("Your Client ID", "Your Client Secret", Environment.PRODUCTION, true);
 BajajBrokingSDKClient bbsdkclient = new BajajBrokingSDKClient(sdkConfig);
 bbsdkclient.setAccessToken("existing_access_token");

```

### 📌 Key Integration Scenarios:
- ✅ Securely initialize the SDK with credentials and environment.
- ✅ Redirect user to Bajaj SSO for authentication.
- ✅ Exchange `auth_code` for `access_token` using `generateSession()`.
- ✅ Store and reuse `access_token` to reduce login overhead.
- ✅ Set up `sessionExpiryHook()` for seamless session management.

---

## 👤 User APIs

### Profile
```java
Profile profile = bbsdkclient.getProfile();
System.out.println("User ID : " + profile.getUserId());
System.out.println("E-Mail ID : " + profile.getEmail());
System.out.println("User Name : " + profile.getUserName());
System.out.println("Exchanges : " + Arrays.toString(profile.getExchanges()));
System.out.println("POA : " + profile.getPoa());
System.out.println("Mobile : " + profile.getMobile());
System.out.println("PAN : " + profile.getPan());
```

### Funds
```java
Funds fund = bbsdkclient.getFunds();
System.out.println("Available Fund : " + fund.getAvailable());
System.out.println("Buy Power : " + fund.getBuypwr());
System.out.println("Cash Available : " + fund.getCashAvailable());
System.out.println("Margin Utilized : " + fund.getMarginUtilized());
System.out.println("Open Balance : " + fund.getOpenBalance());
System.out.println("Pay In : " + fund.getPayIn());
System.out.println("Realized PNL : " + fund.getRealizedPNL());
System.out.println("Un-Realized PNL : " + fund.getUnRealizedPNL());

```

---

## 📁 Orders APIs

### Place Order
```java
OrderRequest orderRequest = new OrderRequest();
orderRequest.setQuantity(1);
orderRequest.setExchange(Constants.EXCHANGE_NSE);
orderRequest.setBuySell(Constants.TRANSACTION_TYPE_BUY);
orderRequest.setOrderTag("Java SDK Test");
orderRequest.setOrderType(Constants.ORDER_TYPE_LIMIT);
orderRequest.setProduct(Constants.PRODUCT_CASH_AND_CARRY);
orderRequest.setValidity(Constants.VALIDITY_DAY);
orderRequest.setSlPrice(0.00);
orderRequest.setLimitPrice(6.30);
orderRequest.setAmo(Constants.AMO);
orderRequest.setDiscQty(0);
orderRequest.setSymbol("IDEA");
Order order = bbsdkclient.placeOrder(orderRequest, Constants.VARIETY_AMO);
System.out.println("Order ID : " + order.getOrderId());
System.out.println("Order Status : " + order.getStatus());
```

### Modify Order
```java
 OrderRequest orderRequest = new OrderRequest();
 orderRequest.setQuantity(1);
 orderRequest.setOrderType(Constants.ORDER_TYPE_LIMIT);
 orderRequest.setValidity(Constants.VALIDITY_DAY);
 orderRequest.setSlPrice(0.00);
 orderRequest.setLimitPrice(6.29);
 orderRequest.setDiscQty(0);
 Order modified = bbsdkclient.modifyOrder(orderRequest, "order_id", Constants.EXCHANGE_NSE, Constants.VARIETY_AMO);
 System.out.println("Order ID : " + order.getOrderId());
 System.out.println("Order Status : " + order.getStatus());
```
### Cancel Order
```java
Order cancelled = bbsdkclient.cancelOrder("order_id", Constants.EXCHANGE_NSE, Constants.VARIETY_REGULAR);
System.out.println("Order ID : " + order.getOrderId());
System.out.println("Order Status : " + order.getStatus());
```

### Get Order Info by ID
```java
Order order = bbsdkclient.getOrderInfo("order_id");
System.out.println("Order ID : " + order.getOrderId());
System.out.println("Symbol : " + order.getSymbol());
System.out.println("Exchange : " + order.getExchange());
System.out.println("Status : " + order.getStatus());
System.out.println("Buy Sell : " + order.getbuySell());
System.out.println("Product : " + order.getProduct());
System.out.println("Quantity : " + order.getQuantity());
System.out.println("Pending Quantity : " + order.getPendingQuantity());
System.out.println("Trade Quantity : " + order.getTradedQuantity());
System.out.println("Limit Price : " + order.getLimitPrice());
System.out.println("Stop/Loss Price : " + order.getStopLossPrice());
System.out.println("Trade Price : " + order.getTradedPrice());
System.out.println("Exchange Order ID : " + order.getExchangeOrderId());
System.out.println("Order Error Reason : " + order.getErrorReason());
System.out.println("Order Time : " + order.getOrderTimestamp());
System.out.println("Order Exchange Time : " + order.getExchangeTimestamp());
System.out.println("Order Trade Time : " + order.getTradeTimestamp());
System.out.println("Order Initiated By : " + order.getInitiatedBy());
System.out.println("Order Modify By : " + order.getModifiedBy());
System.out.println("Disc Quantity : " + order.getDisclosedQuantity());
System.out.println("Validity : " + order.getValidity());
System.out.println("AMO : " + order.getAfterMarketOrder());
System.out.println("Order Type : " + order.getOrderType());
System.out.println("Instrument Type : " + order.getInstrumentType());
```

### Order Book
```java
List<Order> orderbook = bbsdkclient.getOrderBook();
if(orderbook != null && orderbook.size() >0){
        for(int i=0;i<orderbook.size();i++){
            Order order=orderbook.get(i);
            System.out.println("******* Order Details*******");
            System.out.println("Order ID : "+order.getOrderId());
            System.out.println("Symbol : "+order.getSymbol());
            System.out.println("Exchange : "+order.getExchange());
            System.out.println("Status : "+order.getStatus());
            System.out.println("Buy Sell : "+order.getbuySell());
            System.out.println("Product : "+order.getProduct());
            System.out.println("Quantity : "+order.getQuantity());
            System.out.println("Pending Quantity : "+order.getPendingQuantity());
            System.out.println("Trade Quantity : "+order.getTradedQuantity());
            System.out.println("Limit Price : "+order.getLimitPrice());
            System.out.println("Stop/Loss Price : "+order.getStopLossPrice());
            System.out.println("Trade Price : "+order.getTradedPrice());
            System.out.println("Exchange Order ID : "+order.getExchangeOrderId());
            System.out.println("Order Error Reason : "+order.getErrorReason());
            System.out.println("Order Time : "+order.getOrderTimestamp());
            System.out.println("Order Exchange Time : "+order.getExchangeTimestamp());
            System.out.println("Order Trade Time : "+order.getTradeTimestamp());
            System.out.println("Order Initiated By : "+order.getInitiatedBy());
            System.out.println("Order Modify By : "+order.getModifiedBy());
            System.out.println("Disc Quantity : "+order.getDisclosedQuantity());
            System.out.println("Validity : "+order.getValidity());
            System.out.println("AMO : "+order.getAfterMarketOrder());
            System.out.println("Order Type : "+order.getOrderType());
            System.out.println("Instrument Type : "+order.getInstrumentType());
        }
 }
```

### Trade Book
```java
List<Trade> tradebook = bbsdkclient.getTradeBooks();
if(tradebook != null && tradebook.size() >0) {
    for (int i = 0; i < tradebook.size(); i++) {
        Trade trade = tradebook.get(i);
        System.out.println("******* Trade Details*******");
        System.out.println("Order ID : " + trade.getRmsOrderId());
        System.out.println("Symbol : " + trade.getSymbol());
        System.out.println("Exchange : " + trade.getExchange());
        System.out.println("Trade ID : " + trade.getTradeId());
        System.out.println("Buy Sell : " + trade.getBuySell());
        System.out.println("Product : " + trade.getProduct());
        System.out.println("Trade Quantity : " + trade.getTradedQty());
        System.out.println("Exchange Order ID : " + trade.getExchangeOrderId());
        System.out.println("Order Type : " + trade.getOrderType());
        System.out.println("Price : " + trade.getPrice());
        System.out.println("Order Trade Time : " + trade.getTradeTime());
        System.out.println("Order Initiated By : " + trade.getInitiatedBy());
        System.out.println("Order Modify By : " + trade.getModifiedBy());
        System.out.println("************************");
    }
}
```



---

## 📊 Portfolio APIs

### Holdings
```java
 List<Holding> holdings = bbsdkclient.getHoldings();
 if(holdings != null && holdings.size() >0) {
    System.out.println("******* Portfolio Holdings *******");
    for (int i = 0; i < holdings.size(); i++) {
        System.out.println("******* Holding Details *******");
        Holding holding = holdings.get(i);
        
        System.out.println("ISIN : " + holding.getIsin());
        System.out.println("Symbol : " + holding.getSymbol());
        System.out.println("Qty : " + holding.getQuantity());
        System.out.println("Product : " + holding.getProduct());
        System.out.println("Avg Buy Price : " + holding.getAvgBuyPrice());
        ExchangeSecurityInfo nse = holding.getNseSecurityInfo();
        if (nse != null) {
            System.out.println("---- NSE Info ----");
            System.out.println("LTP : " + nse.getLtp());
            System.out.println("Series : " + nse.getSeries());
            System.out.println("Tick Size : " + nse.getTickSize());
            System.out.println("Prev Close : " + nse.getPreviousClose());
        }
        ExchangeSecurityInfo bse = holding.getBseSecurityInfo();
        if (bse != null) {
            System.out.println("---- BSE Info ----");
            System.out.println("LTP : " + bse.getLtp());
            System.out.println("Series : " + bse.getSeries());
            System.out.println("Tick Size : " + bse.getTickSize());
            System.out.println("Prev Close : " + bse.getPreviousClose());
        }
    }
    System.out.println("***************************");
}
```

### Positions
```java
 List<Position> positions = bbsdkclient.getPositions();
if(positions != null && positions.size() >0) {
    for (int i = 0; i < positions.size(); i++) {
        System.out.println("******* Position Details *******");
        Position pos = positions.get(i);
        // Get positions returns position model which contains list of positions.
        System.out.println("Symbol: " + pos.getSymbol());
        System.out.println("Exchange: " + pos.getExchange());
        System.out.println("ISIN: " + pos.getIsin());
        System.out.println("Series: " + pos.getSeries());
        System.out.println("Product: " + pos.getProduct());
        System.out.println("Buy Qty: " + pos.getBuyQty());
        System.out.println("Avg Buy Price: " + pos.getAvgBuyPrice());
        System.out.println("Buy Value: " + pos.getBuyValue());
        System.out.println("Sell Qty: " + pos.getSellQty());
        System.out.println("Avg Sell Price: " + pos.getAvgSellPrice());
        System.out.println("Sell Value: " + pos.getSellValue());
        System.out.println("Net Qty: " + pos.getNetQty());
        System.out.println("Net Value: " + pos.getNetValue());
        System.out.println("Booked P&L: " + pos.getBookedPnl());
        System.out.println("M2M P&L: " + pos.getM2mPnl());
        System.out.println("LTP: " + pos.getLtp());
        System.out.println("P.Close Price: " + pos.getPreviousClosePrice());
        System.out.println("Unsettled Qty: " + pos.getUnsettledQuantity());
        System.out.println("***************************");
    }
}
```

---

## 📈 Market Data APIs

### Market Quote
```java
List<MarketQuote> quotes = bbsdkclient.getMarketQuote("0_11536,0_1333");
    for (int q = 0; q < quotes.size(); q++) {
        MarketQuote quote = quotes.get(q);
        System.out.println("---- Market Quote ----");
        System.out.println("Token: " + quote.getToken());
        System.out.println("Symbol: " + quote.getSymbol());
        System.out.println("Instrument ISIN: " + quote.getInstrumentIsin());
        System.out.println("Last Price: " + quote.getLastPrice());
        System.out.println("Average Price: " + quote.getAveragePrice());
        System.out.println("Volume: " + quote.getVolume());
        System.out.println("OI: " + quote.getOi());
        System.out.println("Net Change: " + quote.getNetChange());
        System.out.println("Total Buy Quantity: " + quote.getTotalBuyQuantity());
        System.out.println("Total Sell Quantity: " + quote.getTotalSellQuantity());
        System.out.println("Lower Circuit Limit: " + quote.getLowerCircuitLimit());
        System.out.println("Upper Circuit Limit: " + quote.getUpperCircuitLimit());
        System.out.println("Last Trade Time: " + quote.getLastTradeTime());
        System.out.println("OI Day High: " + quote.getOiDayHigh());
        System.out.println("OI Day Low: " + quote.getOiDayLow());
        System.out.println("Timestamp: " + quote.getTimestamp());
        
        // Print OHLC
        ExchangeSymbol exchSymbol = quote.getExchSymbol();
        if (exchSymbol != null) {
            OHLC ohlc = exchSymbol.getOhlc();
            if (ohlc != null) {
                System.out.println("---- OHLC ----");
                System.out.println("Open: " + ohlc.getOpen());
                System.out.println("High: " + ohlc.getHigh());
                System.out.println("Low: " + ohlc.getLow());
                System.out.println("Close: " + ohlc.getClose());
            }
            
            // Print Depth
            Depth depth = exchSymbol.getDepth();
            if (depth != null) {
                System.out.println("---- Market Depth (Buy) ----");
                List<DepthEntry> buy = depth.getBuy();
                if (buy != null) {
                    for (int i = 0; i < buy.size(); i++) {
                        DepthEntry entry = buy.get(i);
                        System.out.println("Buy[" + i + "]: Qty=" + entry.getQuantity() + ", Price=" + entry.getPrice() + ", Orders=" + entry.getOrders());
                    }
                }
                
                System.out.println("---- Market Depth (Sell) ----");
                List<DepthEntry> sell = depth.getSell();
                if (sell != null) {
                    for (int i = 0; i < sell.size(); i++) {
                        DepthEntry entry = sell.get(i);
                        System.out.println("Sell[" + i + "]: Qty=" + entry.getQuantity() + ", Price=" + entry.getPrice() + ", Orders=" + entry.getOrders());
                    }
                }
            }
        }
        System.out.println("************************");
    }
```

### Market Chart
```java
ChartRequest chartRequest = new ChartRequest();
chartRequest.setExchId(0);
chartRequest.setFromDate("2025-06-10");
chartRequest.setToDate("2025-06-12");
chartRequest.setTokenSymbol(14366);
chartRequest.setInterval(Constants.CHART_INTERVAL_DAY);

ChartData chartData = bbsdkclient.getChartData(chartRequest);
    System.out.println("Exchange ID : " + chartData.getExchId());
    System.out.println("From Date : " + chartData.getFromDate());
    System.out.println("To Date : " + chartData.getToDate());
    System.out.println("Token Symbol : " + chartData.getTokenSymbol());
    System.out.println("Interval : " + chartData.getInterval());
    List<String> chartDataList = chartData.getChartData();
    for (int i = 0; i < chartDataList.size(); i++) {
        String candleData = chartDataList.get(i);
        System.out.println("    ******* Candle Data*******");
        System.out.println("    Candle Data " + candleData);
        System.out.println("    **************************");
    }
```

---

## 👀 Watchlist APIs

### Get All Watchlists
```java
Watchlist watchlist = bbsdkclient.getAllWatchList();
System.out.println("******* All Watchlist *******");
// Print basic info
System.out.println("User ID: " + watchlist.getUserId());

List<WatchlistItem> items = watchlist.getWatchlistItems();
for (WatchlistItem item : items) {
    System.out.println("Watchlist ID: " + item.getWlId());
    System.out.println("Watchlist Name: " + item.getWlName());
    List<WatchlistData> dataList = item.getWlData();
    System.out.println("Watchlist Number of Scripts : " + dataList.size());
    for (WatchlistData data : dataList) {
        System.out.println("******* Watchlist Data Details :"+item.getWlName()+" *******");
        System.out.println("Symbol: " + data.getSymbol());
        System.out.println("Full Name: " + data.getFullName());
        System.out.println("ISIN: " + data.getIsin());
        System.out.println("Series: " + data.getSeries());
        System.out.println("Exchange: " + data.getExchange());
        System.out.println("Token: " + data.getToken());
        System.out.println("xExchToken: " + data.getxExchToken());
        System.out.println("MSIL Token: " + data.getMsilToken());
        System.out.println("InstType: " + data.getInstType());
        System.out.println("Expiry: " + data.getExpiry());
        System.out.println("Strike Price: " + data.getStrikePrice());
        System.out.println("Market Lot: " + data.getMktLot());
        System.out.println("Order: " + data.getOrd());
        System.out.println("Last Traded Price (LTP): " + data.getLtp());
        System.out.println("Last Traded Time: " + data.getLastTradedTime());
        System.out.println("Last Updated Time: " + data.getLastUpdatedTime());
        System.out.println("Avg Trade Price: " + data.getAvgTradePrice());
        System.out.println("Open Price: " + data.getOpenPrice());
        System.out.println("High Price: " + data.getHighPrice());
        System.out.println("Low Price: " + data.getLowPrice());
        System.out.println("Close Price: " + data.getClosePrice());
        System.out.println("Prev Close: " + data.getPrevClose());
        System.out.println("Tick Size: " + data.getTicksize());
        System.out.println("Volume: " + data.getVolume());
        System.out.println("  ***************************");
    }
}
```

### Get Specific Watchlist
```java
Watchlist watchlist = bbsdkclient.getWatchList("1");
    System.out.println("******* Watchlist *******");
    // Print basic info
    System.out.println("User ID: " + watchlist.getUserId());
    
    List<WatchlistItem> items = watchlist.getWatchlistItems();
    for (WatchlistItem item : items) {
        System.out.println("Watchlist ID: " + item.getWlId());
        System.out.println("Watchlist Name: " + item.getWlName());
        List<WatchlistData> dataList = item.getWlData();
        System.out.println("Watchlist Number of Scripts : " + dataList.size());
        for (WatchlistData data : dataList) {
            System.out.println("******* Watchlist Data Details :"+item.getWlName()+" *******");
            System.out.println("Symbol: " + data.getSymbol());
            System.out.println("Full Name: " + data.getFullName());
            System.out.println("ISIN: " + data.getIsin());
            System.out.println("Series: " + data.getSeries());
            System.out.println("Exchange: " + data.getExchange());
            System.out.println("Token: " + data.getToken());
            System.out.println("xExchToken: " + data.getxExchToken());
            System.out.println("MSIL Token: " + data.getMsilToken());
            System.out.println("InstType: " + data.getInstType());
            System.out.println("Expiry: " + data.getExpiry());
            System.out.println("Strike Price: " + data.getStrikePrice());
            System.out.println("Market Lot: " + data.getMktLot());
            System.out.println("Order: " + data.getOrd());
            System.out.println("Last Traded Price (LTP): " + data.getLtp());
            System.out.println("Last Traded Time: " + data.getLastTradedTime());
            System.out.println("Last Updated Time: " + data.getLastUpdatedTime());
            System.out.println("Avg Trade Price: " + data.getAvgTradePrice());
            System.out.println("Open Price: " + data.getOpenPrice());
            System.out.println("High Price: " + data.getHighPrice());
            System.out.println("Low Price: " + data.getLowPrice());
            System.out.println("Close Price: " + data.getClosePrice());
            System.out.println("Prev Close: " + data.getPrevClose());
            System.out.println("Tick Size: " + data.getTicksize());
            System.out.println("Volume: " + data.getVolume());
            System.out.println("  ***************************");
        }
    }
```

### Update Watchlist
```java
UpdateWatchlistRequest request = new UpdateWatchlistRequest();
    //First get the All Watchlist holding then append new script
    Watchlist watchlist = bbsdkclient.getWatchList("1");
    List<WatchlistItem> items = watchlist.getWatchlistItems();
    StringBuilder stringBuilder = new StringBuilder();
    for (WatchlistItem item : items) {
        List<WatchlistData> dataList = item.getWlData();
        for (WatchlistData data : dataList) {
            if(stringBuilder.length() ==0) {
                stringBuilder.append(data.getExchange()+"@"+data.getxExchToken());
            }else{
                stringBuilder.append(","+data.getExchange()+"@"+data.getxExchToken());
            }
        }
    }
    System.out.println("Existing List of Script "+ stringBuilder.toString());
    stringBuilder.append(",0@1594");
    System.out.println("Updated List of Script "+ stringBuilder.toString());
    UpdateWatchlistRequest updateWatchlistRequest = new UpdateWatchlistRequest();
    updateWatchlistRequest.setWlName("My Watchlist");
    updateWatchlistRequest.setWlId(1);
    updateWatchlistRequest.setWlData(stringBuilder.toString());
    Watchlist updateWatchlist = bbsdkclient.updateWatchList("1",updateWatchlistRequest);
    System.out.println("******* Update Watchlist *******");
    // Print basic info
    System.out.println("User ID: " + watchlist.getUserId());
    
    List<WatchlistItem> upitems = updateWatchlist.getWatchlistItems();
    for (WatchlistItem item : upitems) {
        System.out.println("Watchlist ID: " + item.getWlId());
        System.out.println("Watchlist Name: " + item.getWlName());
        List<WatchlistData> dataList = item.getWlData();
        System.out.println("Watchlist Number of Scripts : " + dataList.size());
        for (WatchlistData data : dataList) {
            System.out.println("******* Watchlist Data Details :"+item.getWlName()+" *******");
            System.out.println("Symbol: " + data.getSymbol());
            System.out.println("Full Name: " + data.getFullName());
            System.out.println("ISIN: " + data.getIsin());
            System.out.println("Series: " + data.getSeries());
            System.out.println("Exchange: " + data.getExchange());
            System.out.println("Token: " + data.getToken());
            System.out.println("xExchToken: " + data.getxExchToken());
            System.out.println("MSIL Token: " + data.getMsilToken());
            System.out.println("InstType: " + data.getInstType());
            System.out.println("Expiry: " + data.getExpiry());
            System.out.println("Strike Price: " + data.getStrikePrice());
            System.out.println("Market Lot: " + data.getMktLot());
            System.out.println("Order: " + data.getOrd());
            System.out.println("Last Traded Price (LTP): " + data.getLtp());
            System.out.println("Last Traded Time: " + data.getLastTradedTime());
            System.out.println("Last Updated Time: " + data.getLastUpdatedTime());
            System.out.println("Avg Trade Price: " + data.getAvgTradePrice());
            System.out.println("Open Price: " + data.getOpenPrice());
            System.out.println("High Price: " + data.getHighPrice());
            System.out.println("Low Price: " + data.getLowPrice());
            System.out.println("Close Price: " + data.getClosePrice());
            System.out.println("Prev Close: " + data.getPrevClose());
            System.out.println("Tick Size: " + data.getTicksize());
            System.out.println("Volume: " + data.getVolume());
            System.out.println("  ***************************");
            }
    }
```

### Rename Watchlist
```java
UpdateWatchlistRequest request = new UpdateWatchlistRequest();
request.setWlId(1);
request.setWlName("Renamed Watchlist");
String response = bbsdkclient.renameWatchList("1", request);
System.out.println("Response : "+response);
```
---
## 🔐 EDIS 

The EDIS module allows you to:
- Retrieve authorized and unauthorized holdings
- Redirect users for EDIS authorization
- Verify EDIS status
- Generate TPIN

---

### ✅ Get EDIS Holdings

Fetches the authorized and unauthorized holdings from the depository.

```java
EDISHoldingResponse edisHolding = bbsdkclient.getEdisHoldings();
System.out.println("DP ID: " + edisHolding.getDpId());

System.out.println("Authorised Holdings:");
for (EDISHolding holding : edisHolding.getAuthorisedHolding()) {
    System.out.println("ISIN: " + holding.getIsin()
    + ", Symbol: " + holding.getSymbol()
    + ", Quantity: " + holding.getQty()
    + ", Settlement Date: " + holding.getSettlementDate());
}

System.out.println("Unauthorised Holdings:");
for (EDISHolding holding : edisHolding.getUnauthorisedHolding()) {
    System.out.println("ISIN: " + holding.getIsin()
    + ", Symbol: " + holding.getSymbol()
    + ", Quantity: " + holding.getQty()
    + ", Settlement Date: " + holding.getSettlementDate());
}
```  
### 🔁 Post Unauthorized Holdings for Redirection
Submit unauthorized holdings to generate a CDSL redirect URL.

```java
EDISHoldingResponse request = new EDISHoldingResponse();
request.setDpId("**************"); 

List<EDISHolding> unauthHoldings = new ArrayList<>();
EDISHolding holding = new EDISHolding();
holding.setIsin("INE154A01025");
holding.setSymbol("IDEA");
holding.setQty(1);
holding.setSettlementDate("20 Jun 2025");

unauthHoldings.add(holding);
request.setUnauthorisedHolding(unauthHoldings);

EDISRedirectResponse redirect = bbsdkclient.postedisUnAuthorizedHoldings(request);

System.out.println("URL: " + redirect.getUrl());
System.out.println("Listen URL: " + redirect.getListenUrl());

for (EDISRedirectParam param : redirect.getParams()) {
    System.out.println("Key: " + param.getKey() + ", Value: " + mask(param.getValue()));
}

```
### ✅ Verify EDIS Authorization Status
Pass the redirect parameters received to verify the EDIS status.

```java
List<EDISRedirectParam> paramList = new ArrayList<>();

EDISRedirectParam msgParam = new EDISRedirectParam();
msgParam.setKey("msg");
msgParam.setValue("********"); 

EDISRedirectParam refParam = new EDISRedirectParam();
refParam.setKey("ReferenceNumber");
refParam.setValue("********"); 

paramList.add(msgParam);
paramList.add(refParam);

String response = bbsdkclient.verifyEdis(paramList);
System.out.println("Verify EDIS Response: " + response);


```
### 🔑 Generate TPIN for EDIS Authorization
Trigger TPIN generation for initiating EDIS flow.

```java
String response = bbsdkclient.generateTPIN();
System.out.println("Generate TPIN Response: " + response);

```
---

## 🔐 Best Practices

- ⚠️ Store sensitive credentials (`Client ID`, `Secret`, `Access Token`) securely.
- ♻️ Reuse access tokens within expiry window to optimize auth flow.
- 🔀 Setup session expiry callback for seamless user experience.
- 📌 Use constants (from `Constants` class) to avoid hardcoding enums and values.

---

For complete sample integration, refer to `Examples.java` in the `/samples` directory.


# 📡 Streaming via WebSocket

The SDK provides real-time market feed capabilities using WebSocket for Bajaj Broking streaming services.

## ✅ Features

- Connect to WebSocket using access token.
- Subscribe to specific instrument tokens.
- Receive live updates for:
    - LTP (Last Traded Price)
    - OHLC (Candlestick data)
    - BID/ASK levels
    - Circuit limits
    - Index values
- Handle all WebSocket lifecycle events (connect, disconnect, error, message).
- Auto-deserialization into strongly-typed POJOs using `StreamDeserializerUtil`.

---

## 🛠️ Integration Steps

1. **Prepare SDK Config**  
   Instantiate the `SDKConfig` with your credentials and environment (`PRODUCTION`).

2. **Obtain Access Token**  
   Use the SSO Login flow to fetch a valid `accessToken`.

3. **Create Stream Client**  
   Create an instance of `BajajBrokingStreamClient` using accessToken and config.

4. **Set Listeners**  
   Set listeners for lifecycle events and message reception.

5. **Connect and Subscribe**  
   Connect to WebSocket and subscribe to instruments using `exchId` and `token`.

---

## 📌 Sample Usage

```java
SDKConfig config = new SDKConfig(
    "your-client-id",          // Replace with actual client ID
    "your-secret",             // Replace with actual secret
    Environment.PRODUCTION,    // Currently only support Production
    false                      // Logging disabled (set true for debug)
);

String accessToken = "your-access-token"; // SSO-generated access token

BajajBrokingStreamClient streamClient = new BajajBrokingStreamClient(accessToken, config);

// Set message listener
streamClient.setOnMessageListener(message -> {
    try {
        List<StreamRecord> records = StreamDeserializerUtil.deserialize(message);
        records.forEach(record -> {
            if (record instanceof LTPRecord ltp) {
                System.out.printf("LTP: %.2f | Token: %d%n", ltp.getLTP(), ltp.getToken());
            }
            // Add additional handlers for OHLCRecord, CktRecord, etc.
        });
    } catch (Exception ex) {
        System.err.println("Invalid JSON received: " + ex.getMessage());
    }
});

// Handle WebSocket lifecycle
streamClient.setOnConnectedListener(() -> {
    System.out.println("WebSocket connected.");
    streamClient.subscribe(0, 11536); // Exchange ID and Token
});

streamClient.setOnDisconnectedListener(() -> System.out.println("WebSocket disconnected."));
streamClient.setOnErrorListener(e -> System.err.println("WebSocket error: " + e.getMessage()));

// Connect to WebSocket server
try {
    streamClient.connect();
} catch (IOException | WebSocketException e) {
    e.printStackTrace();
}
```

---
For complete sample integration, refer to StreamingExampleUsage.java in the /samples directory.
## 📘 Developer Notes

- The `StreamDeserializerUtil` automatically maps feed types like `"LTP"`, `"OHLC"`, `"BIDASK1"`, `"Ckt"`, and `"INDEX"` to their corresponding POJOs.
- All models implement the `StreamRecord` interface.
- Make sure to handle each record type based on your UI or processing needs.
