# Health Monitor

Real-time system health dashboard built with Spring Boot, WebSocket (STOMP + SockJS), OSHI, and Chart.js.

## Features

- Live CPU usage updates every 2 seconds
- Live memory usage (used and total)
- Live disk usage (used and total)
- WebSocket push from server to browser
- Lightweight dashboard with Chart.js trend lines
- Spring Boot Actuator health and metrics endpoints

## Tech Stack

- Java 21
- Spring Boot 4
- Spring WebSocket (STOMP)
- Spring Scheduling
- OSHI (Operating System and Hardware Information)
- Chart.js
- SockJS + STOMP.js
- Maven

## Project Structure

health-monitor/
- src/main/java/com/example/demo/config/WebSocketConfig.java
- src/main/java/com/example/demo/model/SystemMetrics.java
- src/main/java/com/example/demo/service/MetricsService.java
- src/main/java/com/example/demo/DemoApplication.java
- src/main/resources/static/index.html
- src/main/resources/application.properties
- pom.xml

## How It Works

1. MetricsService runs every 2 seconds using @Scheduled.
2. OSHI reads CPU, memory, and disk stats.
3. Server publishes SystemMetrics to /topic/metrics using SimpMessagingTemplate.
4. Browser connects to /ws with SockJS + STOMP.
5. Frontend subscribes to /topic/metrics and updates cards + Chart.js graph.

## Run Locally

### Prerequisites

- Java 21+
- Maven (or use Maven Wrapper in this repo)

### Start the app

Windows PowerShell:

./mvnw.cmd spring-boot:run

macOS/Linux:

./mvnw spring-boot:run

Open in browser:

http://localhost:8080

## Test

Windows PowerShell:

./mvnw.cmd test

macOS/Linux:

./mvnw test

## Configuration

Main settings are in src/main/resources/application.properties:

- spring.application.name=health-monitor
- server.port=8080
- management.endpoints.web.exposure.include=health,metrics
- management.endpoint.health.show-details=always

## WebSocket Endpoints

- Handshake endpoint: /ws
- Topic for client subscription: /topic/metrics

## Notes

- Memory and disk values are currently shown in decimal GB (bytes divided by 1e9).
- If you prefer binary GiB, replace 1e9 with 1024 * 1024 * 1024 in MetricsService.

## Future Improvements

- Add multi-disk aggregation instead of first file store only
- Add connection status indicator history
- Add alert thresholds for CPU and memory
- Add authentication and restricted CORS for production

## License

MIT (or your preferred license)
