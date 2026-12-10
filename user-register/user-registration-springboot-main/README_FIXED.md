# User Registration REST API

## Requirements
- JDK 21
- Maven (or the included Maven wrapper, if available)

## Run
From the project folder:

```bash
mvn clean install
mvn spring-boot:run
```

If Maven is not installed, on Windows try:

```bat
mvnw.cmd clean install
mvnw.cmd spring-boot:run
```

## Swagger
After the application starts, open:
http://localhost:8080/swagger-ui/index.html

## Endpoints
- POST `/api/users/register` — register a user
- GET `/api/users` — list users
- GET `/api/users/{id}` — get one user
- PUT `/api/users/{id}` — update user details
- DELETE `/api/users/{id}` — delete a user

## Registration request example
```json
{
  "firstName": "Mothil",
  "lastName": "Kumar",
  "email": "mothil@example.com",
  "password": "password123",
  "mobileNumber": "9876543210"
}
```

Users are stored in MongoDB in the `user_management` database and remain available after the application restarts. The default MongoDB URI is `mongodb://localhost:27017/user_management`; update `spring.data.mongodb.uri` in `src/main/resources/application.properties` to connect to another MongoDB server. Numeric user IDs are allocated through a MongoDB counter. Passwords are stored as BCrypt hashes and are not returned by the API.
