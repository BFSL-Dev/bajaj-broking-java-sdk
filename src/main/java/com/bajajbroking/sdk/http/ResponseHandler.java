package com.bajajbroking.sdk.http;

import com.bajajbroking.sdk.BajajBrokingSDKClient;
import com.bajajbroking.sdk.http.exceptions.*;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;

/**
 * Response handler for handling all the responses.
 */
public class ResponseHandler {

    public JSONObject handle(Response response, String body) throws IOException, BajajBrokingException, JSONException {
        if(response.code() == 200) {
            // added a check to handle empty response from the backend.
            if (body.length() > 0 && response.header("Content-Type").contains("json")) {
                JSONObject jsonObject = new JSONObject(body);
                if (jsonObject.has("statusCode") && jsonObject.getInt("statusCode") != 0) {
                    throw dealWithException(jsonObject, response.code());
                }
                return jsonObject;
            } else {
                throw new DataException("Unexpected content type received from server: " + response.header("Content-Type") + " " + body, 502);
            }
        }else  if(response.code() == 502) {
            throw new NetworkException("Bad Gateway Error ", 502);
        }else  if(response.code() == 400) {
            throw new InputException("Your request parameters are incorrect", 400);
        }else  if(response.code() == 403) {
            throw new PermissionException("You do not have permission to access this resource.", 403);
        }else  if(response.code() == 404) {
            throw new NotFoundException("The specified resource could not be found", 404);
        }else  if(response.code() == 401) {
            throw new PermissionException("Your API key is wrong.", 401);
        }else  if(response.code() == 429) {
            throw new RateLimitException("You are requesting too many resources! Slow down!", 429);
        }else  if(response.code() == 500) {
            throw new GeneralException("We had a problem with our server. Try again later.", 500);
        }else  if(response.code() == 503) {
            throw new NetworkException("We are temporarily offline for maintenance. Please try again later.", 503);
        }

        return null;
    }

    private BajajBrokingException dealWithException(JSONObject jsonObject, int code) throws JSONException {
         return new BajajBrokingException(jsonObject.getString("message"), code);
    }


}
