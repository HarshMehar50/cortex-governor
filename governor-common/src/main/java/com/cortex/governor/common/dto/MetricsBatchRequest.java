package com.cortex.governor.common.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;
import java.util.List;

public record MetricsBatchRequest(
        @NotBlank String targetId,
        @NotNull Instant timestamp,
        @NotEmpty @Valid List<MetricPoint> metrics
) {}
