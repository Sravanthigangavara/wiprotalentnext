# Day 9: Eureka and OpenFeign
Start eureka-server first, then the three services. Dashboard: http://localhost:8761

Add a student and a course, then POST marks on port 8083. Marks Service checks both through Feign, and LoadBalancer resolves the service names. An unknown id returns 400.

Sample bodies:
- Student: `{"studentName":"Ravi","department":"CSE","email":"ravi@x.com","marks":80}`
- Course: `{"courseName":"Java","credits":4}`
- Marks: `{"studentId":1,"courseId":1,"score":85}`
