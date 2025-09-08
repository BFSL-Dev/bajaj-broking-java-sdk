package com.bajajbroking.sdk.http;

import com.bajajbroking.sdk.BajajBrokingSDKClient;
import okhttp3.*;
import okhttp3.logging.HttpLoggingInterceptor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.net.Proxy;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * Request handler for all Http requests
 */
public class RequestHandler {

    private OkHttpClient client;
    private HttpRequestFactory httpRequestFactory;
    /** Initialize request handler.
     * @param proxy to be set for making requests.*/
    public RequestHandler(Proxy proxy) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.connectTimeout(10000, TimeUnit.MILLISECONDS);
        if(proxy != null) {
            builder.proxy(proxy);
        }

        HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
        logging.setLevel(HttpLoggingInterceptor.Level.BODY);
        if(BajajBrokingSDKClient.ENABLE_LOGGING) {
            client = builder.addInterceptor(logging).build();
        }else {
            client = builder.build();
        }
        httpRequestFactory = new HttpRequestFactory();
    }

    /** Makes a GET request.
     * @return JSONObject which is received by Bajaj Broking Trade Open APIs.
     * @param url is the endpoint to which request has to be sent.
     * @param apiKey is the api key of the Bajaj Broking Open API.
     * @param accessToken is the access token obtained after successful login process.
     * @throws IOException is thrown when there is a connection related error.
     * @throws com.bajajbroking.sdk.http.exceptions.BajajBrokingException is thrown for all Bajaj Broking Open APIs related errors.
     * @throws JSONException is thrown for parsing errors.*/
    public JSONObject getRequest(String url, String apiKey, String accessToken) throws IOException, com.bajajbroking.sdk.http.exceptions.BajajBrokingException, JSONException {
        Request request = httpRequestFactory.createGetRequest(url, apiKey, accessToken);
        Response response = client.newCall(request).execute();
        String body = response.body().string();
        JSONObject json = new ResponseHandler().handle(response, body);
        response.close();
        return json;
    }

    /** Makes a GET request.
     * @return JSONObject which is received by Bajaj Broking Trade Open APIs.
     * @param url is the endpoint to which request has to be sent.
     * @param apiKey is the api key of the Bajaj Broking Open API.
     * @param accessToken is the access token obtained after successful login process.
     * @param params is the map of params which has to be sent as query params.
     * @throws IOException is thrown when there is a connection related error.
     * @throws com.bajajbroking.sdk.http.exceptions.BajajBrokingException is thrown for all Bajaj Broking Open APIs related errors.
     * @throws JSONException is thrown for parsing errors.*/
    public JSONObject getRequest(String url, Map<String, Object> params, String apiKey, String accessToken) throws IOException, com.bajajbroking.sdk.http.exceptions.BajajBrokingException, JSONException {
        Request request = httpRequestFactory.createGetRequest(url, params, apiKey, accessToken);
        Response response = client.newCall(request).execute();
        String body = response.body().string();
        JSONObject json = new ResponseHandler().handle(response, body);
        response.close();
        return json;
    }

    /** Makes a POST request.
     * @return JSONObject which is received by Bajaj Broking Trade Open APIs.
     * @param url is the endpoint to which request has to be sent.
     * @param apiKey is the api key of the Bajaj Broking Open API.
     * @param accessToken is the access token obtained after successful login process.
     * @param params is the map of params which has to be sent in the body.
     * @throws IOException is thrown when there is a connection related error.
     * @throws com.bajajbroking.sdk.http.exceptions.BajajBrokingException is thrown for all Bajaj Broking Open APIs related errors.
     * @throws JSONException is thrown for parsing errors.*/
    public JSONObject postRequest(String url, Map<String, Object> params, String apiKey, String accessToken) throws IOException, com.bajajbroking.sdk.http.exceptions.BajajBrokingException, JSONException {
        Request request = httpRequestFactory.createPostRequest(url, params, apiKey, accessToken);
        Response response = client.newCall(request).execute();
        String body = response.body().string();
        JSONObject json = new ResponseHandler().handle(response, body);
        response.close();
        return json;
    }

    /** Make a JSON POST request.
     * @param url is the endpoint to which request has to be sent.
     * @param apiKey is the api key of the Bajaj Broking Open API.
     * @param accessToken is the access token obtained after successful login process.
     * @param jsonObject is the JSON object of params which has to be sent in the body.
     * @throws IOException is thrown when there is a connection related error.
     * @throws com.bajajbroking.sdk.http.exceptions.BajajBrokingException is thrown for all Bajaj Broking Open APIs related errors.
     * @throws JSONException is thrown for parsing errors.
     * */
    public JSONObject postRequestJSON(String url, JSONObject jsonObject, Map<String, Object> queryParams, String apiKey, String accessToken) throws IOException, com.bajajbroking.sdk.http.exceptions.BajajBrokingException, JSONException {
        Request request = httpRequestFactory.createJsonPostRequest(url, jsonObject, queryParams, apiKey, accessToken);
        Response response = client.newCall(request).execute();
        String body = response.body().string();
        JSONObject json = new ResponseHandler().handle(response, body);
        response.close();
        return json;
    }
    /** Make a JSON POST request.
     * @param url is the endpoint to which request has to be sent.
     * @param apiKey is the api key of the Bajaj Broking Open API.
     * @param accessToken is the access token obtained after successful login process.
     * @throws IOException is thrown when there is a connection related error.
     * @throws com.bajajbroking.sdk.http.exceptions.BajajBrokingException is thrown for all Bajaj Broking Open APIs related errors.
     * @throws JSONException is thrown for parsing errors.
     * */
    public String postRequestJSONHTMLResponse(String url, JSONObject jsonObject,String apiKey, String accessToken) throws IOException, com.bajajbroking.sdk.http.exceptions.BajajBrokingException, JSONException {
        Request request = httpRequestFactory.createJsonPostHtmlResponse(url, jsonObject, apiKey, accessToken);
        Response response = client.newCall(request).execute();
        String body = response.body().string();
        response.close();
        return body;
    }
    /** Makes a PUT request.
     * @return JSONObject which is received by Bajaj Broking Open APIs.
     * @param url is the endpoint to which request has to be sent.
     * @param apiKey is the api key of the Bajaj Broking Open API.
     * @param accessToken is the access token obtained after successful login process.
     * @param jsonObject is the JSON object of params which has to be sent in the body.
     * @param params is the map of params which has to be sent in the body.
     * @throws IOException is thrown when there is a connection related error.
     * @throws com.bajajbroking.sdk.http.exceptions.BajajBrokingException is thrown for all Bajaj Broking Open APIs related errors.
     * @throws JSONException is thrown for parsing errors.*/
    public JSONObject putRequestJSON(String url, JSONObject jsonObject,Map<String, Object> params, String apiKey, String accessToken) throws IOException, com.bajajbroking.sdk.http.exceptions.BajajBrokingException, JSONException {
        Request request = httpRequestFactory.createJsonPutRequest(url, jsonObject,params, apiKey, accessToken);
        Response response = client.newCall(request).execute();
        String body = response.body().string();
        JSONObject json = new ResponseHandler().handle(response, body);
        response.close();
        return json;
    }
    /** Makes a PUT request with JSON Body.
     * @return JSONObject which is received by Bajaj Broking Open APIs.
     * @param url is the endpoint to which request has to be sent.
     * @param apiKey is the api key of the Bajaj Broking Open API.
     * @param accessToken is the access token obtained after successful login process.
     * @param params is the map of params which has to be sent in the body.
     * @throws IOException is thrown when there is a connection related error.
     * @throws com.bajajbroking.sdk.http.exceptions.BajajBrokingException is thrown for all Bajaj Broking Open APIs related errors.
     * @throws JSONException is thrown for parsing errors.*/
    public JSONObject putRequest(String url, Map<String, Object> params, String apiKey, String accessToken) throws IOException, com.bajajbroking.sdk.http.exceptions.BajajBrokingException, JSONException {
        Request request = httpRequestFactory.createPutRequest(url, params, apiKey, accessToken);
        Response response = client.newCall(request).execute();
        String body = response.body().string();
        JSONObject json = new ResponseHandler().handle(response, body);
        response.close();
        return json;
    }
    /** Makes a DELETE request.
     * @return JSONObject which is received by Bajaj Broking Trade Open APIs.
     * @param url is the endpoint to which request has to be sent.
     * @param apiKey is the api key of the Bajaj Broking Open API.
     * @param accessToken is the access token obtained after successful login process.
     * @param params is the map of params which has to be sent in the query params.
     * @throws IOException is thrown when there is a connection related error.
     * @throws com.bajajbroking.sdk.http.exceptions.BajajBrokingException is thrown for all Bajaj Broking Open APIs related errors.
     * @throws JSONException is thrown for parsing errors.*/
    public JSONObject deleteRequest(String url, Map<String, Object> params, String apiKey, String accessToken) throws IOException, com.bajajbroking.sdk.http.exceptions.BajajBrokingException, JSONException {
        Request request = httpRequestFactory.createDeleteRequest(url, params, apiKey, accessToken);
        Response response = client.newCall(request).execute();
        String body = response.body().string();
        JSONObject json = new ResponseHandler().handle(response, body);
        response.close();
        return json;
    }

    /** Makes a GET request.
     * @return JSONObject which is received by Bajaj Broking Trade Open APIs.
     * @param url is the endpoint to which request has to be sent.
     * @param apiKey is the api key of the Bajaj Broking Open API.
     * @param accessToken is the access token obtained after successful login process.
     * @param commonKey is the key that has to be sent in query param for quote calls.
     * @param values is the values that has to be sent in query param like 265, 256265, NSE:INFY.
     * @throws IOException is thrown when there is a connection related error.
     * @throws com.bajajbroking.sdk.http.exceptions.BajajBrokingException is thrown for all Bajaj Broking Open APIs related errors.
     * @throws JSONException is thrown for parsing errors.
     * */
    public JSONObject getRequest(String url, String commonKey, String[] values, String apiKey, String accessToken) throws IOException, com.bajajbroking.sdk.http.exceptions.BajajBrokingException, JSONException {
        Request request = httpRequestFactory.createGetRequest(url, commonKey, values, apiKey, accessToken);
        Response response = client.newCall(request).execute();
        String body = response.body().string();
        JSONObject json = new ResponseHandler().handle(response, body);
        response.close();
        return json;
    }

}