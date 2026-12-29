# Day 12: Kafka
1. Start the broker: `docker run -p 9092:9092 apache/kafka:3.8.0`
2. Start eureka-server, the services and api-gateway.
3. POST a student to localhost:8080/api/students.
4. The marks-service console prints `Received: Registered ...`.
