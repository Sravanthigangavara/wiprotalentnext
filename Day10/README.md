# Day 10: API Gateway
Start eureka-server, the three services, then api-gateway.

| Direct | Through gateway |
|---|---|
| localhost:8081/students | localhost:8080/api/students |
| localhost:8082/courses | localhost:8080/api/courses |
| localhost:8083/marks | localhost:8080/api/marks |

Direct access needs every port. The gateway gives one entry point and finds services through Eureka (`lb://`), a central place for security and logging.

Sample bodies:
- Student: `{"studentName":"Ravi","department":"CSE","email":"ravi@x.com","marks":80}`
- Course: `{"courseName":"Java","credits":4}`
- Marks: `{"studentId":1,"courseId":1,"score":85}`
