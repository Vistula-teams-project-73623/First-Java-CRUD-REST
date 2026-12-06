

# First Java CRUD REST
## Pull Requests
- Partner's PR in my repo: https://github.com/vistula-team-project-73238/First-Java-CRUD-REST/pull/1
- My PR in my partner's repo: https://github.com/Vistula-teams-project-73623/First-Java-CRUD-REST/pull/1
A Spring Boot REST API for managing customers. The REST API and any application UI should use the same customer repository.

## Requirements

- Java 21
- Maven (or the included Maven Wrapper)

## Run locally

From the project directory on Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The application listens on `http://localhost:8080`. Customer data is stored in the configured H2 database.

## API

All request and response bodies use JSON.

| Method | Endpoint | Purpose |
| --- | --- | --- |
| `GET` | `/api/customers` | List customers |
| `GET` | `/api/customers?name=John` | Search first and last names, case-insensitively |
| `GET` | `/api/customers/{id}` | Get one customer (`404` if absent) |
| `POST` | `/api/customers` | Create a customer (`201` when created; `400` for invalid input) |
| `PUT` | `/api/customers/{id}` | Replace a customer's fields (`404` if absent) |
| `DELETE` | `/api/customers/{id}` | Delete a customer (`204` when deleted; `404` if absent) |
| `GET` | `/api/info` | Return student ID, application name, and version |
| `GET` | `/api/customers/statistics` | Return the dynamic customer count and contributor ID |

Customer JSON:

```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com"
}
```

For example, create a customer and then list/search customers:

```powershell
Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/customers `
  -ContentType 'application/json' `
  -Body '{"firstName":"John","lastName":"Doe","email":"john.doe@example.com"}'

Invoke-RestMethod -Uri 'http://localhost:8080/api/customers?name=John'
```

`POST` and `PUT` require nonblank first and last names and a valid email address. The generated `id` must not be supplied to `POST`.

## Assignment submission items

- Student ID: `73623`
- Add screenshots of the running application and API requests under `doc/`.
- Add links here to both merged collaboration pull requests when they are available.
