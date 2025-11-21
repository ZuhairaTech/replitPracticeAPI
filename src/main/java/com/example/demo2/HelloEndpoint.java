package com.example.demo2;

import com.example.demo2.hello.HelloRequest;
import com.example.demo2.hello.HelloResponse;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class HelloEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/demo2/hello";

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "helloRequest")
    @ResponsePayload
    public HelloResponse sayHello(@RequestPayload HelloRequest request) {
        HelloResponse response = new HelloResponse();
        String name = request.getName();
        if (name == null || name.isBlank()) {
            name = "Guest";
        }
        response.setMessage("Hello, " + name + " from SOAP service!");
        return response;
    }
}