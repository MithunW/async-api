package com.hackathon.asyncapi;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/cache")
public class DraftCacheController {

    // simple embedded cache
    private final Map<String, String> cache = new ConcurrentHashMap<>();

    @PostMapping
    public ResponseEntity<Response> cacheField(@RequestBody DraftPayload payload) {
        System.out.println(">>> Received from SF: caseId=" + payload.getCaseId()
                + ", fieldName=" + payload.getFieldName()
                + ", value=" + payload.getValue());
        String key = payload.getCaseId() + ":" + payload.getFieldName();
        cache.put(key, payload.getValue());
        Response response = new Response();
        response.setResponseText("Successfully cached Draft");
        return ResponseEntity.ok().body(response);
    }
}
