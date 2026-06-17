package com.pravin.api.dto;

import lombok.Data;

@Data
public class SummaryDto {

    private int total_elements_received;
    private int valid_elements_processed;
    private int invalid_elements_ignored;
}