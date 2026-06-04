.PHONY: help build deploy test clean scan

help:
	@echo "🚀 Spring Boot Microservices - Available Commands"
	@echo ""
	@echo "  make build          - Build Docker image"
	@echo "  make run            - Run with docker-compose"
	@echo "  make deploy         - Deploy to Kubernetes"
	@echo "  make test           - Run unit tests"
	@echo "  make scan           - Run security scan (Trivy)"
	@echo "  make clean          - Clean up containers/images"

build:
	./mvnw clean package -DskipTests
	docker build -t fadelmuhammad/product-service:latest .

run:
	docker-compose up -d
	@echo "✅ Services running:"
	@echo "  API: http://localhost:8080"
	@echo "  Swagger: http://localhost:8080/swagger-ui.html"

deploy:
	kubectl apply -f k8s/
	kubectl rollout status deployment/product-service

test:
	./mvnw test

scan:
	docker run --rm -v /var/run/docker.sock:/var/run/docker.sock \
		aquasec/trivy image fadelmuhammad/product-service:latest

clean:
	docker-compose down -v
	./mvnw clean
