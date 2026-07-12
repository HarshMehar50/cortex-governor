CREATE TABLE targets (
    id          VARCHAR(128) PRIMARY KEY,
    name        VARCHAR(255) NOT NULL,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE metric_samples (
    time         TIMESTAMPTZ NOT NULL,
    target_id    VARCHAR(128) NOT NULL,
    metric_name  VARCHAR(255) NOT NULL,
    value        DOUBLE PRECISION NOT NULL,
    labels_json  JSONB NOT NULL DEFAULT '{}'::jsonb,
    PRIMARY KEY (time, target_id, metric_name)
);

CREATE INDEX idx_metric_samples_target_time
    ON metric_samples (target_id, time DESC);

INSERT INTO targets (id, name) VALUES ('sample-workload-1', 'sample-workload');
