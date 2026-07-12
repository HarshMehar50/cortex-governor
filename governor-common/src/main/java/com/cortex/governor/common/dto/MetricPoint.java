package com.cortex.governor.common.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Map;

public record MetricPoint(
        @NotBlank String name,
        @NotNull Double value,
        Map<String, String> labels
) {}
