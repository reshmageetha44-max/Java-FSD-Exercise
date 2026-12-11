$ErrorActionPreference = "Stop"
Write-Host "Checking Java and Maven..." -ForegroundColor Cyan
java -version
mvn -version
Write-Host "Starting MongoDB with Docker Compose..." -ForegroundColor Cyan
docker compose up -d
Write-Host "Starting Approval Workflow API..." -ForegroundColor Green
mvn spring-boot:run
