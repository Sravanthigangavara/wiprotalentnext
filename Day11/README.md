# Day 11: Resilience4J
Start all applications as in Day 10.
1. GET localhost:8081/students/courses returns courses. State in localhost:8081/actuator/health is CLOSED.
2. Stop course-service and call it 5 times. The fallback appears and the state becomes OPEN.
3. After 10s, call once. The state becomes HALF_OPEN.
4. Restart course-service, wait for it to register, and call 3 times. The state returns to CLOSED.
