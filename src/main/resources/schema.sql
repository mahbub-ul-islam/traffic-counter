CREATE SCHEMA IF NOT EXISTS traffic_monitor;

CREATE TABLE traffic_monitor.traffic (
     id BIGINT PRIMARY KEY AUTO_INCREMENT,
     timestamp TIMESTAMP NOT NULL UNIQUE,
     vehicle_count BIGINT NOT NULL,
     version BIGINT,
     is_deleted BOOLEAN DEFAULT FALSE,
     created_at TIMESTAMP,
     created_by VARCHAR(255),
     updated_at TIMESTAMP,
     updated_by VARCHAR(255)
);

CREATE INDEX idx_traffic_timestamp ON traffic_monitor.traffic(timestamp);