# Java FSD Exercises

This repository contains three independent Spring Boot REST APIs. Each API stores its records in MongoDB and has its own default database.

## Requirements

- JDK 21
- MongoDB running locally on port 27017, or a MongoDB URI configured in the selected app's `application.properties`

The default databases are `user_management`, `employee_management`, and `approval_workflow`. User and employee IDs keep their numeric API format; MongoDB counters generate them safely across restarts. User passwords are stored as BCrypt hashes and are never included in API responses.

## Run an application

Start MongoDB first. Then open PowerShell in one of these folders and run `.\mvnw.cmd spring-boot:run`:

- `user-register/user-registration-springboot-main/userregistration` — port 8080
- `employee-management/employee-management/Java FSD Exercise` — port 8081
- `approval-workflow` — port 8082

Set `MONGODB_URI` in the environment or update the `spring.data.mongodb.uri` property in that application's `src/main/resources/application.properties` to use MongoDB Atlas or another server. MongoDB unique indexes are enabled for user email and employee email/mobile number.

Swagger UI is available at `/swagger-ui/index.html` on each port.

## Approval workflow

Create a request with `POST /api/approvals`:

```json
{
  "requestType": "LEAVE",
  "title": "Annual leave",
  "description": "Requesting leave for three days.",
  "requestedBy": "Alex Morgan"
}
```

New requests start as `PENDING`. List all requests with `GET /api/approvals`, or filter with `GET /api/approvals?status=PENDING`. Retrieve one with `GET /api/approvals/{id}`.

Approve with `POST /api/approvals/{id}/approve`:

```json
{
  "reviewer": "Team Lead",
  "comments": "Approved."
}
```

Reject with `POST /api/approvals/{id}/reject` using the same fields and a non-empty `comments` reason. Requests can move from `PENDING` to `APPROVED` or `REJECTED` once; later decisions return `409 Conflict`. Decision responses include the reviewer and timestamps.

## MongoDB connection

Each app reads its MongoDB URI from `spring.data.mongodb.uri`. The default is `mongodb://localhost:27017/<database-name>`. Update the property in an individual app to use a secured MongoDB connection string; do not commit credentials to Git.
