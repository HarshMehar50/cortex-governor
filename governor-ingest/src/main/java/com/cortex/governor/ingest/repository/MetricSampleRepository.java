package com.cortex.governor.ingest.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.time.Instant;

@Repository
public class MetricSampleRepository {

    private final JdbcTemplate jdbcTemplate;

    public MetricSampleRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(String targetId, Instant time, String metricName, double value, String labelsJson) {
        jdbcTemplate.update(
                """
                INSERT INTO metric_samples(time, target_id, metric_name, value, labels_json)
                VALUES (?, ?, ?, ?, ?::jsonb)
                """,
                Timestamp.from(time),
                targetId,
                metricName,
                value,
                labelsJson == null ? "{}" : labelsJson
        );
    }
}
