package com.pravin.api.controller;

import com.pravin.api.dto.RequestDto;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class BfhlController {

    @PostMapping("/bfhl")
    public Map<String, Object> process(
            @RequestBody RequestDto request,
            @RequestHeader("X-Request-Id") String requestId) {

        return Map.of(
                "is_success", true,
                "request_id", requestId,
                "received_data", request.getData()
        );
    }
}