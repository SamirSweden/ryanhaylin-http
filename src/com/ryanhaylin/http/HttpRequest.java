package com.ryanhaylin.http;

import java.util.Map;

public class HttpRequest {
    private final  String url;
    private final  String method;
    private final Map<String , String> headers;
    private String body;

    HttpRequest(String url , String method , Map<String , String> headers, String body){
        this.url = url;
        this.method = method;
        this.headers = headers;
        this.body = body;
    }


    public String getUrl(){
        return  url;
    }
    public String getMethod(){
        return  method;
    }
    public Map<String , String> getHeaders(){
        return  headers;
    }
    public String getBody(){
        return  body;
    }

}
