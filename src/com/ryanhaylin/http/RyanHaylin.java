package com.ryanhaylin.http;

import java.util.HashMap;

public class RyanHaylin {
    private String url;
    private String method = "GET";
    private final HashMap<String , String> headers = new HashMap<>();
    private String body;

    private  final  HttpClient client = new NativeHttpClient();

    public RyanHaylin(){}

    public RyanHaylin url(String url){
        this.url = url;
        return  this;
    }

    public RyanHaylin method(String method){
        this.method = method;
        return  this;
    }

    public RyanHaylin header(String key , String value){
        this.headers.put(key, value);
        return  this;
    }

    public RyanHaylin body(String body){
        this.body = body;
        return  this;
    }

    public String send() throws  Exception{
        if(this.url == null) throw new  IllegalStateException("Url is required!");

        HttpRequest request = new HttpRequest(url , method ,headers,body);

        return  client.execute(request);
    }
}
