# GenAI exercises
Paste each prompt into a GenAI tool, check the answer, and record it here.

1. "Give REST test cases for /students CRUD with expected status codes." Check: create 200, unknown id 404, malformed JSON 400.
2. "Explain `Communications link failure` in Spring Boot and how to debug it." Check: MySQL running, port, URL, credentials.
3. "Write SQL for students above 75 marks and average marks per department."
```sql
SELECT * FROM student WHERE marks > 75;
SELECT department, AVG(marks) FROM student GROUP BY department;
```
4. "Review this service class." Paste StudentService. Points to consider: validation, DTOs, pagination, transactions.
