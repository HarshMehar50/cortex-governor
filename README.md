# Cortex Governor

Container-aware monitor and resource governor for JVM workloads.

Day-1 scaffold: metrics ingest pipeline, sample workload with stress endpoints, and observability stack.

## Architecture (Day 1)

```
sample-workload ──► Prometheus ──► Grafana
       │
       └── (manual/agent) POST /ingest/v1/metrics ──► governor-ingest ──► PostgreSQL + Redis
```

## Prerequisites

- Java 21
- Maven 3.9+
- Docker Desktop (with Docker Compose)

## Quick Start

```bash
# Start the full stack
docker compose up --build

# Or using Make (Git Bash / WSL)
make up
```

## Services

| Service | URL | Description |
|---------|-----|-------------|
| sample-workload | http://localhost:8080 | Demo JVM app with stress endpoints |
| governor-ingest | http://localhost:8081 | Metrics ingestion API |
| Prometheus | http://localhost:9090 | Metrics scraping |
| Grafana | http://localhost:3000 | Dashboards (admin / admin) |
| PostgreSQL | localhost:5432 | Time-series storage |
| Redis | localhost:6379 | Latest metric snapshots |

## Verify

```bash
# Health checks
curl http://localhost:8080/actuator/health
curl http://localhost:8081/actuator/health

# Send demo metrics
curl -X POST http://localhost:8081/ingest/v1/metrics \
  -H "Authorization: Bearer dev-agent-key" \
  -H "Content-Type: application/json" \
  -d "{\"targetId\":\"sample-workload-1\",\"timestamp\":\"2026-07-11T12:00:00Z\",\"metrics\":[{\"name\":\"container.cpu.percent\",\"value\":72.5,\"labels\":{\"source\":\"demo\"}}]}"

# CPU stress test
curl "http://localhost:8080/stress/cpu?durationSeconds=20&threads=2"
```

## Modules

| Module | Purpose |
|--------|---------|
| `governor-common` | Shared DTOs |
| `governor-ingest` | Metrics ingestion (PostgreSQL + Redis) |
| `sample-workload` | Demo workload with Actuator + stress endpoints |

## Local Development (without Docker)

```bash
# Start infrastructure only
docker compose up postgres redis -d

# Build and run
mvn clean package -DskipTests
java -jar governor-ingest/target/governor-ingest-0.1.0-SNAPSHOT.jar
java -jar sample-workload/target/sample-workload-0.1.0-SNAPSHOT.jar
```

## Environment Variables

Copy `.env.example` to `.env` and adjust as needed.

| Variable | Default | Description |
|----------|---------|-------------|
| `POSTGRES_URL` | `jdbc:postgresql://localhost:5432/governor` | Database URL |
| `POSTGRES_USER` | `governor` | Database user |
| `POSTGRES_PASSWORD` | `governor` | Database password |
| `REDIS_HOST` | `localhost` | Redis host |
| `REDIS_PORT` | `6379` | Redis port |
| `INGEST_API_KEY` | `dev-agent-key` | Agent API key for ingest |

## Roadmap

- [ ] `governor-agent` — sidecar metric collector
- [ ] `governor-api` — policy and target management REST API
- [ ] `governor-engine` — policy evaluation engine
- [ ] `governor-executor` — action executor (scale, throttle, notify)
- [ ] AWS ECS deployment

## License

MIT
