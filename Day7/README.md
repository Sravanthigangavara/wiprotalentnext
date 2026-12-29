# Day 7: Monolithic application
Run `mvn spring-boot:run`. APIs: /students, /courses, /marks, /departments.

## Module dependencies
- Student depends on Department (department name).
- Marks depends on Student (studentId) and Course (courseId).
- Course and Department are independent.

## Architecture
```mermaid
flowchart TD
C[Client] --> A[Single Spring Boot app]
A --> S[Student] & CO[Course] & M[Marks] & D[Department]
S --> D
M --> S & CO
A --> DB[(monodb)]
```

## Monolithic vs microservices
| Point | Monolithic | Microservices |
|---|---|---|
| Deployment | One unit | Each service separately |
| Database | Shared | One per service |
| Scaling | Whole app | Only the busy service |
| Failure | Can stop everything | Usually isolated |
| Communication | Method calls | REST or messaging |

Sample bodies:
- Student: `{"studentName":"Ravi","department":"CSE","email":"ravi@x.com","marks":80}`
- Course: `{"courseName":"Java","credits":4}`
- Marks: `{"studentId":1,"courseId":1,"score":85}`
