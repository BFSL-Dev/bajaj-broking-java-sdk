package com.bajajbroking.sdk.sample;
import com.bajajbroking.sdk.config.Environment;
import com.bajajbroking.sdk.config.SDKConfig;
import com.bajajbroking.sdk.BajajBrokingSDKClient;
import com.bajajbroking.sdk.http.SessionExpiryHook;
import com.bajajbroking.sdk.http.exceptions.BajajBrokingException;
import com.bajajbroking.sdk.models.TokenSet;
import org.json.JSONException;

import java.io.IOException;

/**
 * This class has example of how to initialize Bajaj Broking Java Sdk and make rest api calls to place order, get orders, modify order, cancel order,
 * get positions, get holdings, get instruments, logout user, get trades
 */
public class Test {

    public static void main(String[] args){
        try {
            //First you need to create the sdkconfig object where you need to set the clientId,clientSecret for APIs
            //you can also set the Environment which to use like PRODUCTION
            //If you wish to enable debug logs send true in the constructor, this will log request and response.
            SDKConfig sdkConfig = new SDKConfig("Your Client ID","Your Client Secrete", Environment.PRODUCTION,false);
            // Initialize Sdk with config object.
            BajajBrokingSDKClient bbsdkclient = new BajajBrokingSDKClient(sdkConfig);
            // If you wish to set proxy then pass proxy as a second parameter in the constructor with config. syntax:- new BajajBrokingSDKClient(config, proxy).
            // BajajBrokingSDKClient bbsdkclient = new BajajBrokingSDKClient(sdkConfig, userProxy);
            // Set session expiry callback.
            bbsdkclient.setSessionExpiryHook(new SessionExpiryHook() {
                @Override
                public void sessionExpired() {
                    System.out.println("session expired");
                }
            });
            //you should get access token using bajaj sso login and then use access token to make any Bajaj Broking api call.
            /* The request token can to be obtained after completion of login process. Check out https://apitrading.bajajbroking.in/login for more information.
            A auth code is valid for only a couple of minutes and can be used only once. An access token is valid for one whole day. Don't call this method for every app run.
            Once an access token is received it should be stored in preferences or database for further usage.
            */
            //To Get access token call generateSession Methode pass auth code which received in redirect url
            //Grant Type as authorization_code
            TokenSet tokenset = bbsdkclient.generateSession("YOUR-AUTH-CODE","authorization_code");
            //Get the access token
            String accessToken = tokenset.getAccessToken();
            //String accessToken = "YOUR-ACCESS-KEY";
            //Set the access token to SDK client object.

            /* In case You already have the access token: you also use the SDK by directly setting the access token without calling the generateSession Method
             SDKConfig sdkConfig = new SDKConfig("Your Client ID","Your Client Secrete", Environment.PRODUCTION,true);
             BajajBrokingSDKClient bbsdkclient = new BajajBrokingSDKClient(sdkConfig);
             bbsdkclient.setAccessToken(accessToken);
            */
            bbsdkclient.setAccessToken(accessToken);
            System.out.println("Access Token : "+accessToken);
            Examples examples = new Examples();
            examples.getProfile(bbsdkclient);
            examples.getFunds(bbsdkclient);
            examples.placeOrder(bbsdkclient);
            examples.cancelOrder(bbsdkclient);
            examples.modifyOrder(bbsdkclient);
            examples.orderInfo(bbsdkclient);
            examples.orderBook(bbsdkclient);
            examples.tradeBook(bbsdkclient);
            examples.getChartData(bbsdkclient);
            examples.getMarketQuote(bbsdkclient);
            examples.getPositions(bbsdkclient);
            examples.getHoldings(bbsdkclient);
            examples.getAllWatchlist(bbsdkclient);
            examples.getWatchlist(bbsdkclient);
            examples.updateWatchlist(bbsdkclient);
            examples.renameWatchlist(bbsdkclient);
            examples.getEdisHoldings(bbsdkclient);
            examples.postedisUnAuthorizedHoldings(bbsdkclient);
            examples.verifyEdis(bbsdkclient);
            examples.generateTPIN(bbsdkclient);


        } catch (BajajBrokingException e) {
            System.out.println(e.message+" "+e.code+" "+e.getClass().getName());
        } catch (JSONException e) {
            e.printStackTrace();
        }catch (IOException e) {
            e.printStackTrace();
        }

    }
}