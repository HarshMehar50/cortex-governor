.PHONY: up down build test stress-cpu ingest-demo

up:
	docker compose up --build

down:
	docker compose down -v

build:
	mvn -q clean package -DskipTests

test:
	mvn -q test

stress-cpu:
	curl "http://localhost:8080/stress/cpu?durationSeconds=20&threads=2"

ingest-demo:
	curl -X POST http://localhost:8081/ingest/v1/metrics \
	  -H "Authorization: Bearer dev-agent-key" \
	  -H "Content-Type: application/json" \
	  -d "{\"targetId\":\"sample-workload-1\",\"timestamp\":\"2026-07-11T12:00:00Z\",\"metrics\":[{\"name\":\"container.cpu.percent\",\"value\":72.5,\"labels\":{\"source\":\"demo\"}}]}"
