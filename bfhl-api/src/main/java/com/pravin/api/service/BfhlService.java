package com.pravin.api.service;

import com.pravin.api.dto.ResponseDto;
import java.util.List;

public interface BfhlService {

    ResponseDto process(
            List<String> data,
            String requestId
    );
}