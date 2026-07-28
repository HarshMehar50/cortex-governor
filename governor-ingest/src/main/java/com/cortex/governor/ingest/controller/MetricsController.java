package com.cortex.governor.ingest.controller;

import com.cortex.governor.common.dto.MetricsBatchRequest;
import com.cortex.governor.common.dto.MetricsBatchResponse;
import com.cortex.governor.ingest.service.MetricsService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ingest/v1")
public class MetricsController {

    private final MetricsService metricsService;

    public MetricsController(MetricsService metricsService) {
        this.metricsService = metricsService;
    }
    // test
    @PostMapping("/metrics")
    public ResponseEntity<MetricsBatchResponse> ingest(@Valid @RequestBody MetricsBatchRequest request) {
        MetricsBatchResponse response = metricsService.ingest(request);
        return ResponseEntity.accepted().body(response);
    }
}
