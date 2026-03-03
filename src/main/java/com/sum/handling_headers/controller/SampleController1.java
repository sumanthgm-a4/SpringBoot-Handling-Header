package com.sum.handling_headers.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class SampleController1 {

    // Using @RequestHeader - most common
    @GetMapping("/method1")
    public String method1(@RequestHeader(value = "User-Agent-X") String userAgent) {
        return "User Agent is : " + userAgent;
    }

    // Optional Header using "required = false" (returns null if not passed)
    // Default Header value using "defaultValue"
    @GetMapping("/method2")
    public String method2(
        @RequestHeader(value = "X-Request-Id", required = false) String requestId
        // @RequestHeader(value = "X-Request-Id", defaultValue = "N/A") String requestId
    ) {
        return "Request Id: " + requestId;
    }

    // Getting all headers
    @GetMapping("/method3")
    public String method3(@RequestHeader HttpHeaders headers) {
        return headers.toString();
    } 

    // Using HttpServletRequest - low-level way
    @GetMapping("/method4")
    public String method4(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        return header;
    }

    // Adding headers in response using ResponseEntity
    @GetMapping("/method5")
    public ResponseEntity<String> method5() {
        return ResponseEntity
                .ok()
                .header("Custom-Header", "Hello")
                .body("Done");
    }

    // @RequestMapping with Headers Condition - 
    // Allow request only if header exists and matches
    @GetMapping(value = "/method6", headers = "X-API-VERSION=1")
    public String method6() {
        return "Version 1";
    }
}
