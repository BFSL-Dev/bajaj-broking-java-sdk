package com.bajajbroking.sdk.sample;

import com.bajajbroking.sdk.BajajBrokingSDKClient;
import com.bajajbroking.sdk.http.exceptions.BajajBrokingException;
import com.bajajbroking.sdk.models.*;
import com.bajajbroking.sdk.utils.Constants;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Examples {

    /**
     * Gets Profile
     */
    public void getProfile(BajajBrokingSDKClient bbsdkclient) throws IOException, BajajBrokingException {
        Profile profile = bbsdkclient.getProfile();
        System.out.println("**** User Profile *****");
        System.out.println("User ID : " + profile.getUserId());
        System.out.println("E-Mail ID : " + profile.getEmail());
        System.out.println("User Name : " + profile.getUserName());
        System.out.println("Exchanges : " + Arrays.toString(profile.getExchanges()));
        System.out.println("POA : " + profile.getPoa());
        System.out.println("Mobile : " + profile.getMobile());
        System.out.println("PAN : " + profile.getPan());
        System.out.println("*********************");
    }

    /**
     * Gets Funds.
     */
    public void getFunds(BajajBrokingSDKClient bbsdkclient) throws BajajBrokingException, IOException {
        Funds fund = bbsdkclient.getFunds();
        System.out.println("******* Funds *******");
        System.out.println("Available Fund : " + fund.getAvailable());
        System.out.println("Buy Power : " + fund.getBuypwr());
        System.out.println("Cash Available : " + fund.getCashAvailable());
        System.out.println("Margin Utilized : " + fund.getMarginUtilized());
        System.out.println("Open Balance : " + fund.getOpenBalance());
        System.out.println("Pay In : " + fund.getPayIn());
        System.out.println("Realized PNL : " + fund.getRealizedPNL());
        System.out.println("Un-Realized PNL : " + fund.getUnRealizedPNL());
        System.out.println("************************");
    }

    /**
     * Place Order
     */
    public void placeOrder(BajajBrokingSDKClient bbsdkclient) throws BajajBrokingException, IOException {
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
        System.out.println("******* Order Place *******");
        System.out.println("Order ID : " + order.getOrderId());
        System.out.println("Order Status : " + order.getStatus());
        System.out.println("************************");
    }

    /**
     * Modify Order
     */
    public void modifyOrder(BajajBrokingSDKClient bbsdkclient) throws BajajBrokingException, IOException {
        OrderRequest orderRequest = new OrderRequest();
        orderRequest.setQuantity(1);
        orderRequest.setOrderType(Constants.ORDER_TYPE_LIMIT);
        orderRequest.setValidity(Constants.VALIDITY_DAY);
        orderRequest.setSlPrice(0.00);
        orderRequest.setLimitPrice(6.29);
        orderRequest.setDiscQty(0);
        Order order = bbsdkclient.modifyOrder(orderRequest, "250616000039869", Constants.EXCHANGE_NSE, Constants.VARIETY_AMO);
        System.out.println("******* Modify Order *******");
        System.out.println("Order ID : " + order.getOrderId());
        System.out.println("Order Status : " + order.getStatus());
        System.out.println("************************");
    }

    /**
     * Cancel an order
     */
    public void cancelOrder(BajajBrokingSDKClient bbsdkclient) throws BajajBrokingException, IOException {
        Order order = bbsdkclient.cancelOrder("250613000015149", Constants.EXCHANGE_NSE, Constants.VARIETY_REGULAR);
        System.out.println("******* Order Cancel *******");
        System.out.println("Order ID : " + order.getOrderId());
        System.out.println("Order Status : " + order.getStatus());
        System.out.println("************************");
    }

    /**
     * Get Order Info for Mentioned Order ID
     */
    public void orderInfo(BajajBrokingSDKClient bbsdkclient) throws BajajBrokingException, IOException {
        Order order = bbsdkclient.getOrderInfo("250711000032833");
        if(order != null) {
            System.out.println("******* Order Details*******");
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
            System.out.println("************************");
        }else{
            System.out.println("Order Not Found !!");
        }

    }

    /**
     * Get Order Book
     */
    public void orderBook(BajajBrokingSDKClient bbsdkclient) throws BajajBrokingException, IOException {
        List<Order> orderbook = bbsdkclient.getOrderBook();
        if(orderbook != null && orderbook.size() >0) {
            System.out.println("******* Order Book *******");
            for (int i = 0; i < orderbook.size(); i++) {
                Order order = orderbook.get(i);
                System.out.println("******* Order Details*******");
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
                System.out.println("************************");
            }
        }else{
            System.out.println("No Order in OrderBook !!");
        }
    }

    /**
     * Get Trade Book
     */
    public void tradeBook(BajajBrokingSDKClient bbsdkclient) throws BajajBrokingException, IOException {
        List<Trade> tradebook = bbsdkclient.getTradeBooks();
        if(tradebook != null && tradebook.size() >0) {
            System.out.println("******* Trade Book *******");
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
        }else{
            System.out.println("No Trades in TradeBook !!");
        }
    }

    /**
     * Chart Historical Data
     */
    public void getChartData(BajajBrokingSDKClient bbsdkclient) throws BajajBrokingException, IOException {
        ChartRequest chartRequest = new ChartRequest();
        chartRequest.setExchId(0);
        chartRequest.setFromDate("2025-06-10");
        chartRequest.setToDate("2025-06-12");
        chartRequest.setTokenSymbol(14366);
        chartRequest.setInterval(Constants.CHART_INTERVAL_DAY);
        ChartData chartData = bbsdkclient.getChartData(chartRequest);
        System.out.println("******* Chart Data *******");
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
        System.out.println("************************");
    }

    /**
     * Get Market Quote Details for Exchange Token
     */
    public void getMarketQuote(BajajBrokingSDKClient bbsdkclient) throws BajajBrokingException, IOException {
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

    }

    /**
     * Get all positions.
     */
    public void getPositions(BajajBrokingSDKClient bbsdkclient) throws BajajBrokingException, IOException {
        List<Position> positions = bbsdkclient.getPositions();
        if(positions != null && positions.size() >0) {
            System.out.println("******* Positions *******");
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
        }else{
            System.out.println("No Open Positions !!");
        }
    }
    /**
     * Get all holdings from portfolio.
     */
    public void getHoldings(BajajBrokingSDKClient bbsdkclient) throws BajajBrokingException, IOException {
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
        }else{
            System.out.println("No Holdings Found !!");
        }
    }
    /**
     * Get the All Watchlist and all holdings of each watchlist
     */
    public void getAllWatchlist(BajajBrokingSDKClient bbsdkclient) throws BajajBrokingException, IOException {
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
    }
    /**
     * Get the Watchlist and all holdings of each watchlist
     */
    public void getWatchlist(BajajBrokingSDKClient bbsdkclient) throws BajajBrokingException, IOException {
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
    }
    /**
     * Update Watchlist and all holdings of each watchlist
     */
    public void updateWatchlist(BajajBrokingSDKClient bbsdkclient) throws BajajBrokingException, IOException {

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
    }
    /**
     * Rename Watchlist and all holdings of each watchlist
     */
    public void renameWatchlist(BajajBrokingSDKClient bbsdkclient) throws BajajBrokingException, IOException {
        UpdateWatchlistRequest updateWatchlistRequest = new UpdateWatchlistRequest();
        updateWatchlistRequest.setWlName("My Watchlist-2");
        updateWatchlistRequest.setWlId(1);
        String response = bbsdkclient.renameWatchList("1",updateWatchlistRequest);
        System.out.println("******* Rename Watchlist *******");
        System.out.println("Response : "+response);
        System.out.println("********************************");
    }

    /**
     * get Edis Authorized and Unauthorized holdings
     */
        public void getEdisHoldings(BajajBrokingSDKClient bbsdkclient) throws BajajBrokingException, IOException {
            EDISHoldingResponse edisholding = bbsdkclient.getEdisHoldings();
        System.out.println(" ******** Edis Holdings ********");
        System.out.println(" DP ID: " + edisholding.getDpId());
        System.out.println(" Authorised Holdings:");
        for (EDISHolding holding : edisholding.getAuthorisedHolding()) {
            System.out.println("ISIN: " + holding.getIsin()
                    + ", Symbol: " + holding.getSymbol()
                    + ", Quantity: " + holding.getQty()
                    + ", Settlement Date: " + holding.getSettlementDate());
        }

        System.out.println(" Unauthorised Holdings:");
        for (EDISHolding holding : edisholding.getUnauthorisedHolding()) {
            System.out.println("ISIN: " + holding.getIsin()
                    + ", Symbol: " + holding.getSymbol()
                    + ", Quantity: " + holding.getQty()
                    + ", Settlement Date: " + holding.getSettlementDate());
        }
        System.out.println(" ****************************");
    }
    /**
     * Get Edis Redirection Parameter
     */
    public void postedisUnAuthorizedHoldings(BajajBrokingSDKClient bbsdkclient) throws BajajBrokingException, IOException {
        EDISHoldingResponse edisUnAuthorizedHolding = new EDISHoldingResponse();
        edisUnAuthorizedHolding.setDpId("XXXXXXXXXXXXXX");
        List<EDISHolding> listOfHolding = new ArrayList<>();
        EDISHolding edisHolding1 = new EDISHolding();
        edisHolding1.setIsin("INE154A01025");
        edisHolding1.setSymbol("IDEA");
        edisHolding1.setQty(1);
        edisHolding1.setSettlementDate("20 Jun 2025");
        listOfHolding.add(edisHolding1);
        edisUnAuthorizedHolding.setUnauthorisedHolding(listOfHolding);
        EDISRedirectResponse edisRedirectResponse = bbsdkclient.postedisUnAuthorizedHoldings(edisUnAuthorizedHolding);
        System.out.println(" ******** Edis Redirection Params ********");
        System.out.println(" url : " + edisRedirectResponse.getUrl());
        System.out.println(" listenUrl : " + edisRedirectResponse.getListenUrl());
        System.out.println(" params:");
        for (EDISRedirectParam param : edisRedirectResponse.getParams()) {
            System.out.println(" key : " + param.getKey()
                    + ", value: " + param.getValue());
        }

        System.out.println(" ****************************");
    }
    /**
     * verify Edis
     */
    public void verifyEdis(BajajBrokingSDKClient bbsdkclient) throws BajajBrokingException, IOException {
        List<EDISRedirectParam> listOfParam = new ArrayList<>();
        EDISRedirectParam param1 = new EDISRedirectParam();
        param1.setKey("msg");
        param1.setValue("YOUR-MESAGE");
        EDISRedirectParam param2 = new EDISRedirectParam();
        param2.setKey("ReferenceNumber");
        param2.setValue("YOUR-REFERENCE-NUMBER");
        listOfParam.add(param1);
        listOfParam.add(param2);
        String response = bbsdkclient.verifyEdis(listOfParam);
        System.out.println("******* Verify Edis Response *******");
        System.out.println("Response : "+response);
        System.out.println("********************************");
    }
    /**
     * Generate TPIN
     */
    public void generateTPIN(BajajBrokingSDKClient bbsdkclient) throws BajajBrokingException, IOException {
        String response = bbsdkclient.generateTPIN();
        System.out.println("******* Generate TPIN *******");
        System.out.println("Response : "+response);
        System.out.println("********************************");
    }

}