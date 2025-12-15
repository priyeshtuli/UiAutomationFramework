package apiOps;

import io.restassured.specification.RequestSpecification;
import io.restassured.response.Response;
import com.google.gson.JsonObject;
import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class APIOps {

    Map<String,String> requestHeaders;

    public APIOps(String url) {
        RestAssured.baseURI = url;
        List<Header> requestHeaders= new ArrayList<Header>();
    }

    RequestSpecification httpRequest;
    Response httpResponse;

    public int hitUrl(Method method, String url) {
        httpRequest = RestAssured.given();
//        httpRequest.header("Accept", "application/json");
        httpRequest.headers(requestHeaders);
        httpResponse = httpRequest.request(method, url);
        return httpResponse.getStatusCode();
    }

    // adds Json body as string
    public void addJsonPayload(String payload) {
        JsonObject json = new JsonObject();
        httpRequest.body(payload);
    }

    public void addJsonPayload(String key, String value) {
        JsonObject json = new JsonObject();
        json.addProperty(key, value);
        httpRequest.body(json);
    }

    // adds headers for the request
    public void addHeaders(HashMap<String, String> headers) {
        Map<String,String> requestHeaders= headers;

        for(Map.Entry<String, String> header : headers.entrySet()) {
            requestHeaders.putAll(headers);
        }
        httpRequest.headers(requestHeaders);
    }

    public void addHeader(String key, String value) {
        requestHeaders.put(key, value);
    }

    public void auth(String username, String password, String url) {
        RestAssured.baseURI = url;
//        RestAssured.oauth(username, password, url);
    }
}