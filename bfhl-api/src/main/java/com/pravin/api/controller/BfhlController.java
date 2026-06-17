package com.pravin.api.controller;

import com.pravin.api.dto.RequestDto;
import com.pravin.api.dto.ResponseDto;
import com.pravin.api.service.BfhlService;

import org.springframework.web.bind.annotation.*;

@RestController
public class BfhlController {

    private final BfhlService bfhlService;

    public BfhlController(BfhlService bfhlService) {
        this.bfhlService = bfhlService;
    }

    @PostMapping("/bfhl")
    public ResponseDto process(
            @RequestBody RequestDto request,
            @RequestHeader("X-Request-Id") String requestId) {

        return bfhlService.process(
                request.getData(),
                requestId
        );
    }
}