# Student Management REST API

**Md. Abu Bakor · IT24014**  
Software Engineering and Project Management

Java 21 · Spring Boot 3.5.7 · Spring Web · Maven · Jakarta Validation

Manage student records through five JSON endpoints. Records are stored in memory, sorted by student ID and cleared when the application stops.

[Controller](src/main/java/com/example/studentapi/StudentController.java) · [Student model](src/main/java/com/example/studentapi/Student.java) · [Tests](src/test/java/com/example/studentapi/StudentApiTest.java) · [Postman collection](postman/Students.postman_collection.json)

## Run locally

Open `pom.xml` as a project in IntelliJ IDEA, select JDK 21, allow Maven to import dependencies and run `StudentApiApplication`. Alternatively, with Maven installed, use these commands in the project root.

```sh
mvn test
mvn spring-boot:run
```

Open http://localhost:8080/api/students to see the initial empty list.

## API reference

| Method | Path | Action | Success |
| --- | --- | --- | --- |
| POST | /api/students | Register a unique ID | 201 Created |
| GET | /api/students | List students | 200 OK |
| GET | /api/students/101 | Read record 101 | 200 OK |
| PUT | /api/students/101 | Replace record 101 | 200 OK |
| DELETE | /api/students/101 | Remove record 101 | 204 No Content |

### Example request body

Send JSON with `Content-Type: application/json`. For PUT, include all fields, keep the ID equal to the path ID and change the semester to `6th`.

```json
{
  "id": 101,
  "name": "Rahim Ahmed",
  "email": "rahim@gmail.com",
  "department": "CSE",
  "semester": "5th"
}
```

Invalid fields or mismatched IDs return **400**. Missing records return **404**. A duplicate POST returns **409** and preserves the original record.

## Reproduce the Postman tests

1. Start the server with an empty store. Import the JSON file from `postman/` into Postman Desktop.
2. Send requests 01–05 in order. Each includes a status check. The first four also check the response data.
3. Capture the method, URL, response status and response body for each request. DELETE returns an empty body.
4. Open `docs/Report.html` locally in a browser, select the five images and click **Save PDF**. Use A4 with headers and footers disabled. Save as `docs/Assignment_Report.pdf`. The selected images are embedded in the printed PDF and are cleared if the page reloads.
