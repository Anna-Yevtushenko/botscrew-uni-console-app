## Task

Create a simple Spring Boot java project with the console interface for university, which consists of departments and lectors. The lectors could work in more than one department. A lector could have one degree:
- assistant
- associate professor
- professor


> [!WARNING]
> All data is stored in the relational database
---

```java
User Input: Who is head of department {department_name}
Answer: Head of {department_name} department is {head_of_department_name}
```

```java
User Input: Show {department_name} statistics
Answer:
assistans - {assistams_count}
associate professors - {associate_professors_count}
professors -{professors_count}
```

```java
User Input: Show the average salary for the department {department_name}
Answer: The average salary of {department_name} is {average_salary}
```

```java
User Input: Show count of employee for {department_name}
Answer: {employee_count}
```
