# FlowForge

A self-hosted mini pipeline orchestration platform. Define pipelines as jobs, trigger runs, modify job config at runtime, and track execution status.

## Features
- [x] Pipeline Job Config service: CRUD, validation, versioning
- [ ] Run engine with retries and timeouts
- [ ] Integration service with circuit breaker
- [ ] Developer support bot
- [ ] Dashboard and Cypress tests

## Quick start
    docker compose up --build

Service runs at http://localhost:8080

## API example
    curl -X POST http://localhost:8080/api/v1/job-configs \
      -H "Content-Type: application/json" \
      -d '{"name":"build","pipelineId":"p1","command":"mvn package","timeoutSeconds":600,"maxRetries":2}'
