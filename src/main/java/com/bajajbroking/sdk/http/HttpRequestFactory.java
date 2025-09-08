package com.bajajbroking.sdk.http;

import com.bajajbroking.sdk.utils.Constants;
import com.bajajbroking.sdk.utils.Utility;
import okhttp3.*;
import org.json.JSONObject;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Factory class to create HTTP requests for various methods like GET, POST, PUT, DELETE.
 */
public class HttpRequestFactory {

    private static final String USER_AGENT = "BajajBroking-JavaSDK/"+ Constants.SDK_VERSION;

    private Request.Builder baseRequestBuilder(String url, String apiKey, String accessToken) {
        Request.Builder builder = new Request.Builder()
                .url(url)
                .header("Content-type", "application/json")
                .header("User-Agent", USER_AGENT)
                .header("X-Application","OpenAPI")
                .header("X-AppId",apiKey)
                .header("X-AppVersion",Constants.SDK_VERSION)
                .header("X-ClientRequestId", String.valueOf(UUID.randomUUID()))
                .header("X-ClientPublicIPV4","1.1.1.1");
                if (accessToken != null && !accessToken.isEmpty()) {
                    builder.header("Authorization", "Bearer "+ accessToken);
                }
                try {
                    builder.header("X-MacAddress", Utility.getMacAddress());
                } catch (SocketException e) {
                    //e.printStackTrace();
                }
                try {
                    builder.header("X-ClientLocalIPV4", Utility.getLocalIP());
                } catch (UnknownHostException e) {
                    //e.printStackTrace();
                }
        return builder;
    }

    private HttpUrl buildUrlWithParams(String url, Map<String, Object> params) {
        HttpUrl.Builder httpBuilder = HttpUrl.parse(url).newBuilder();
        if (params != null) {
            params.forEach((key, value) -> httpBuilder.addQueryParameter(key, value.toString()));
        }
        return httpBuilder.build();
    }
    /**
     * Creates a basic GET request without any query parameters.
     *
     * @param url the endpoint to which the request has to be sent
     * @param apiKey the API key of the Bajaj Broking Open API
     * @param accessToken the access token obtained after successful login process
     * @return OkHttp Request object
     */
    public Request createGetRequest(String url, String apiKey, String accessToken) {
        return baseRequestBuilder(url, apiKey, accessToken).get().build();
    }
    /**
     * Creates a GET request with query parameters.
     * @param url API endpoint
     * @param params query parameters
     * @param apiKey API key
     * @param accessToken access token
     * @return OkHttp Request object
     */
    public Request createGetRequest(String url, Map<String, Object> params, String apiKey, String accessToken) {
        HttpUrl finalUrl = buildUrlWithParams(url, params);
        return baseRequestBuilder(finalUrl.toString(), apiKey, accessToken).get().build();
    }

    /**
     * Creates a GET request for repeated query keys (e.g., quotes).
     * @param url API endpoint
     * @param commonKey key to repeat
     * @param values multiple values to pass under the same key
     * @param apiKey API key
     * @param accessToken access token
     * @return OkHttp Request object
     */
    public Request createGetRequest(String url, String commonKey, String[] values, String apiKey, String accessToken) {
        Map<String, Object> params = new HashMap<>();
        for (String value : values) {
            params.put(commonKey, value);
        }
        return createGetRequest(url, params, apiKey, accessToken);
    }

    /**
     * Creates a POST request with form data.
     * @param url API endpoint
     * @param bodyParams form body parameters
     * @param apiKey API key
     * @param accessToken access token
     * @return OkHttp Request object
     */
    public Request createPostRequest(String url, Map<String, Object> bodyParams, String apiKey, String accessToken) {
        FormBody.Builder formBuilder = new FormBody.Builder();
        bodyParams.forEach((k, v) -> formBuilder.add(k, v.toString()));
        return baseRequestBuilder(url, apiKey, accessToken).post(formBuilder.build()).build();
    }

    /**
     * Creates a POST request with JSON object in body.
     * @param url API endpoint
     * @param jsonObject data to post
     * @param queryParams additional query parameters
     * @param apiKey API key
     * @param accessToken access token
     * @return OkHttp Request object
     */
    public Request createJsonPostRequest(String url, JSONObject jsonObject, Map<String, Object> queryParams, String apiKey, String accessToken) {
        MediaType JSON = MediaType.parse("application/json; charset=utf-8");
        HttpUrl finalUrl = (queryParams != null && !queryParams.isEmpty())
                ? buildUrlWithParams(url, queryParams)
                : HttpUrl.parse(url);
        RequestBody body = RequestBody.create(jsonObject.toString(), JSON);
        return baseRequestBuilder(finalUrl.toString(), apiKey, accessToken).post(body).build();
    }

    /**
     * Creates a PUT request with form data.
     * @param url API endpoint
     * @param params body parameters
     * @param apiKey API key
     * @param accessToken access token
     * @return OkHttp Request object
     */
    public Request createPutRequest(String url, Map<String, Object> params, String apiKey, String accessToken) {
        FormBody.Builder formBuilder = new FormBody.Builder();
        params.forEach((k, v) -> formBuilder.add(k, v.toString()));
        return baseRequestBuilder(url, apiKey, accessToken).put(formBuilder.build()).build();
    }
    /**
     * Creates a PUT request with JSON object in body.
     * @param url API endpoint
     * @param jsonObject data to post
     * @param queryParams additional query parameters
     * @param apiKey API key
     * @param accessToken access token
     * @return OkHttp Request object
     */
    public Request createJsonPutRequest(String url, JSONObject jsonObject, Map<String, Object> queryParams, String apiKey, String accessToken) {
        MediaType JSON = MediaType.parse("application/json; charset=utf-8");
        HttpUrl finalUrl = (queryParams != null && !queryParams.isEmpty())
                ? buildUrlWithParams(url, queryParams)
                : HttpUrl.parse(url);
        RequestBody body = RequestBody.create(jsonObject.toString(), JSON);
        return baseRequestBuilder(finalUrl.toString(), apiKey, accessToken).put(body).build();
    }
    /**
     * Creates a DELETE request with query parameters.
     * @param url API endpoint
     * @param params query parameters
     * @param apiKey API key
     * @param accessToken access token
     * @return OkHttp Request object
     */
    public Request createDeleteRequest(String url, Map<String, Object> params, String apiKey, String accessToken) {
        HttpUrl finalUrl = buildUrlWithParams(url, params);
        return baseRequestBuilder(finalUrl.toString(), apiKey, accessToken).delete().build();
    }
    /**
     * Creates a POST request with JSON body and expects HTML response (Accept: text/html).
     *
     * @param url API endpoint
     * @param jsonObject JSON body to send
     * @param apiKey API key
     * @param accessToken access token
     * @return OkHttp Request object
     */
    public Request createJsonPostHtmlResponse(String url, JSONObject jsonObject, String apiKey, String accessToken) {
        MediaType JSON = MediaType.parse("application/json; charset=utf-8");
        RequestBody body = RequestBody.create(jsonObject.toString(), JSON);

        Request.Builder builder = baseRequestBuilder(url, apiKey, accessToken)
                .post(body)
                .header("Accept", "text/html; charset=utf-8");

        return builder.build();
    }
}
