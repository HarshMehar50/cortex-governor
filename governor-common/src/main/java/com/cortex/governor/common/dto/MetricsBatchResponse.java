package com.cortex.governor.common.dto;

public record MetricsBatchResponse(
        String status,
        int accepted,
        String targetId
) {}
