package com.ryanhaylin.http;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public interface  HttpClient{
    String execute(HttpRequest request) throws  Exception;
}

class NativeHttpClient implements HttpClient {

    @Override
    public String execute(HttpRequest request) throws Exception {
        URL url = new URL(request.getUrl());
        HttpURLConnection connection =
                (HttpURLConnection) url.openConnection();
        connection.setRequestMethod(connection.getRequestMethod());

        request.getHeaders().forEach(connection::setRequestProperty); // set ua

        if(request.getBody() != null && !request.getBody().isEmpty()){
            connection.setDoInput(true);

            try(OutputStream os = connection.getOutputStream()){
                byte[] input = request.getBody().getBytes(StandardCharsets.UTF_8);
                os.write(input , 0, input.length);
            }
        }

        try(BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))){
            StringBuilder response = new StringBuilder();

            String line;

            while((line = in.readLine()) != null) {
                response.append(line);
            }
            return  response.toString();
        } finally {
            connection.disconnect();
        }


    }
}
