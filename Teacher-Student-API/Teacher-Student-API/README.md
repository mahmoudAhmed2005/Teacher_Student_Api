# Teacher Student API

A bidirectional many-to-many relationship: each teacher can teach multiple students and each student can have multiple teachers. `TEACHER_STUDENTS` is the join table. Teacher owns the relationship. DTOs contain nested basic information without recursion.

## Endpoints
| Method | Path | Purpose |
|---|---|---|
| POST | /teachers | Create teacher |
| POST | /students | Create student |
| PUT | /teachers/{teacherId}/students/{studentId} | Link teacher and student (idempotent) |
| GET | /teachers | All teachers with students |
| GET | /teachers/{id} | Teacher with students |
| GET | /students | All students with teachers |
| GET | /students/{id} | Student with teachers |

Create payload: `{"name":"Ahmed Ali"}`. Link requests need no body. Names are the assumed basic fields because the assignment did not specify entity attributes.

## Run locally
Java 17+, Maven, and an Oracle database are required. Open `pom.xml` in IntelliJ, reload Maven, and run `Application.java`, or execute `mvn spring-boot:run`.
Set `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` to match your database (defaults: localhost:1521:XE, hr, hr). Set `SERVER_PORT` if 8080 is occupied. Use separate schemas if desired.
Import `API.postman_collection.json` in Postman and replace ID variables with IDs returned by create requests.
The archive contains editable source files; extract it before uploading to GitHub.
