package com.bajajbroking.sdk.sample;

import com.bajajbroking.sdk.BajajBrokingSDKClient;
import com.bajajbroking.sdk.config.Environment;
import com.bajajbroking.sdk.config.SDKConfig;

public class TestGenerateSSOURL {
    public static void main(String args[]){
        //First you need to create the sdkconfig object where you need to set the clientId,clientSecret for APIs
        //you can also set the Environment which to use like PRODUCTION
        //If you wish to enable debug logs send true in the constructor, this will log request and response.
        SDKConfig sdkConfig = new SDKConfig("Your Client ID","Your Client Secrete", Environment.PRODUCTION,false);
        // Initialize Sdk with config object.
        BajajBrokingSDKClient bbsdkclient = new BajajBrokingSDKClient(sdkConfig);
        // If you wish to set proxy then pass proxy as a second parameter in the constructor with config. syntax:- new BajajBrokingSDKClient(config, proxy).
        //BajajBrokingSDKClient bbsdkclient = new BajajBrokingSDKClient(sdkConfig, userProxy);

        //Generate the Login URL for Bajaj SSO Page
        //You need to pass Redirection URL where you need to get back post user authentication at Bajaj Broking SSO Page
        //Response Type as code you need auth code which will append to redirect url
        //State need to pass
        String SSOLoginURL = bbsdkclient.getLoginURL("YOUR-CALLBACK-URL","code","1234");
        System.out.println(SSOLoginURL);
    }
}
