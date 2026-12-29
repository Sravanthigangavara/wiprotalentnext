# Day 13: Backend mini project
Run database.sql, start Kafka, eureka-server, the services, then api-gateway. Import postman.json into Postman.
Tests: `mvn test` in student-service. Swagger: /swagger-ui.html on ports 8081, 8082 and 8083.

```mermaid
flowchart LR
P[Postman] --> G[Gateway] --> S[Student] & C[Course] & M[Marks]
S -- student-events --> K[Kafka] --> M
S -- Resilience4J --> C
S --> D1[(studentdb)]
C --> D2[(coursedb)]
M --> D3[(marksdb)]
```
