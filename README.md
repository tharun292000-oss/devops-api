# devops-api

A hands-on DevOps project: a Spring Boot REST API with PostgreSQL, containerized with Docker, deployed on Kubernetes, and built through CI/CD pipelines in Jenkins and Azure DevOps with a SonarQube quality gate.

Personal learning project, built and run locally on WSL2.

## Architecture

```
GitHub -> Jenkins / Azure DevOps
          Build + Test (Maven)
          -> SonarQube scan -> Quality Gate
          -> Docker build -> Docker Hub
Run: Docker Compose (local)  or  Kubernetes (kind)
```

## Tech stack

Java 17, Spring Boot, Maven, PostgreSQL, Docker, Docker Compose, Kubernetes (kind), Jenkins, Azure DevOps, SonarQube, Docker Hub, Git, Bash

## Repository layout

| Path | What it is |
|---|---|
| `src/` | Spring Boot application and unit test |
| `Dockerfile` | Multi-stage build (Maven build stage, JRE runtime, non-root user, health check) |
| `docker-compose.yml` | API and Postgres with health checks and a named volume |
| `k8s/` | Kubernetes manifests: Secret (example), Postgres, ConfigMap, API |
| `Jenkinsfile` | Jenkins pipeline |
| `azure-pipelines.yml` | Azure DevOps pipeline |

## API endpoints

| Endpoint | Description |
|---|---|
| `GET /api/version` | App name and version (from `APP_VERSION`) |
| `GET /api/tasks` | List tasks |
| `POST /api/tasks` | Create a task |
| `GET /actuator/health` | Health check (includes liveness and readiness) |

## Run with Docker Compose

```bash
cp .env.example .env        # then edit the values
docker compose up -d --build
curl localhost:8080/api/version
```

Data is stored in a named volume, so it survives `docker compose down`.

## Run on Kubernetes (kind)

```bash
kind create cluster --name devops
docker build -t devops-api:1.0 .
kind load docker-image devops-api:1.0 --name devops
cp k8s/01-secret.example.yaml k8s/01-secret.yaml   # set real values; this file is git-ignored
kubectl apply -f k8s/
kubectl port-forward svc/api 8080:80
```

Tested: self-healing (deleted pods are recreated), rolling update, and rollback with `kubectl rollout undo`.

## CI/CD pipeline

1. Build and test with Maven
2. SonarQube scan
3. Quality gate (the pipeline stops if it fails)
4. Docker build, tagged with the build number and `latest`
5. Push to Docker Hub

Credentials are stored in Jenkins credentials or Azure DevOps variable groups, never in the repo.

## What I learned

- Inside a container, `localhost` means the container itself, so services reach each other by name on a shared network.
- Configuration lives outside the image (environment variables, ConfigMap, Secret).
- Containers are disposable, so data needs a volume.
- Read the first error line, since later lines are usually fallout.

## Not done yet

Ingress, Prometheus/Grafana monitoring, Terraform/AWS.
