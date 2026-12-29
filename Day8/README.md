# Day 8: Independent microservices
Run `mvn spring-boot:run` inside each folder. Test GET, POST, PUT, DELETE in Postman:
- http://localhost:8081/students
- http://localhost:8082/courses
- http://localhost:8083/marks

Sample bodies:
- Student: `{"studentName":"Ravi","department":"CSE","email":"ravi@x.com","marks":80}`
- Course: `{"courseName":"Java","credits":4}`
- Marks: `{"studentId":1,"courseId":1,"score":85}`
