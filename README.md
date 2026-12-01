# First Java CRUD REST

- **Student ID:** 71669
- Spring Boot 3, Java 17, H2 file database (`./data`), JSON REST API

## Run
```
mvn spring-boot:run
```
App: http://localhost:8080 . Requests to try are in `requests.http`.

## Endpoints
| Method | URL | Result |
|---|---|---|
| GET | /api/customers | 200, all customers |
| GET | /api/customers/{id} | 200, or 404 |
| POST | /api/customers | 201, or 400 on invalid body |
| PUT | /api/customers/{id} | 200, 400, or 404 |
| DELETE | /api/customers/{id} | 204, or 404 |
| GET | /api/customers?name=John | 200, filtered by first or last name |
| GET | /api/info | studentId, applicationName, version |
| GET | /api/customers/statistics | totalCustomers, contributorStudentId |

## Examples
```
curl -X POST localhost:8080/api/customers -H "Content-Type: application/json" \
  -d '{"firstName":"John","lastName":"Smith","email":"john@example.com"}'
curl "localhost:8080/api/customers?name=john"
curl -i localhost:8080/api/customers/999     # 404
```

## Screenshots
See the `doc/` folder.

## Pull Requests
- Statistics endpoint (partner -> me): https://github.com/Siialitski71669/First-Java-CRUD-REST/pull/2 (merged)


