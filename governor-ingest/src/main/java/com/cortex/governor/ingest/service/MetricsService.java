package com.cortex.governor.ingest.service;

import com.cortex.governor.common.dto.MetricPoint;
import com.cortex.governor.common.dto.MetricsBatchRequest;
import com.cortex.governor.common.dto.MetricsBatchResponse;
import com.cortex.governor.ingest.repository.MetricSampleRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
public class MetricsService {

    private final MetricSampleRepository repository;
    private final StringRedisTemplate redis;
    private final ObjectMapper objectMapper;

    public MetricsService(
            MetricSampleRepository repository,
            StringRedisTemplate redis,
            ObjectMapper objectMapper) {
        this.repository = repository;
        this.redis = redis;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public MetricsBatchResponse ingest(MetricsBatchRequest request) {
        Map<String, String> latest = new HashMap<>();

        for (MetricPoint point : request.metrics()) {
            String labelsJson = toJson(point.labels());
            repository.save(
                    request.targetId(),
                    request.timestamp(),
                    point.name(),
                    point.value(),
                    labelsJson
            );
            latest.put(point.name(), String.valueOf(point.value()));
        }

        String redisKey = "target:" + request.targetId() + ":latest";
        redis.opsForHash().putAll(redisKey, latest);
        redis.opsForHash().put(redisKey, "_updated_at", request.timestamp().toString());

        return new MetricsBatchResponse("accepted", request.metrics().size(), request.targetId());
    }

    private String toJson(Map<String, String> labels) {
        if (labels == null || labels.isEmpty()) {
            return "{}";
        }
        try {
            return objectMapper.writeValueAsString(labels);
        } catch (JsonProcessingException e) {
            return "{}";
        }
    }
}
