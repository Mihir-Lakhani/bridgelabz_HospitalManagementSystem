# Hospital Management System

A small Spring Boot API for user registration, JWT login, and patient records.

## Run

Create the MySQL database `hospital_management_system`. Set your database username and password in `src/main/resources/application.properties`. Set `JWT_SECRET` to a private value of at least 32 characters before sharing or deploying the app. For local practice, the project includes a demo secret.

```powershell
.\mvnw.cmd spring-boot:run
```

## API

| Method | Path | Purpose |
| --- | --- | --- |
| POST | `/api/auth/register` | Register with `name` (or `username`), `email`, and `password` |
| POST | `/api/auth/login` | Log in with `email` and `password`; returns a JWT |
| POST | `/api/patients` | Create a patient |
| GET | `/api/patients` | List active patients |
| GET | `/api/patients/{id}` | Read one patient |
| PUT | `/api/patients/{id}` | Update one patient |
| DELETE | `/api/patients/{id}` | Soft delete one patient |

The older `/api/user/register`, `/api/user/login`, `?id=` read/delete paths, and `/api/patients/harddelete?id=` remain available. Every patient request needs `Authorization: Bearer <token>`. The registration endpoint assigns the `USER` role, which can use the patient APIs.

Patient fields: `name`, `age`, `gender`, `disease`, `address`, and `phoneNumber`. Gender accepts `MALE` or `FEMALE`, regardless of letter case. The password must be 8 to 64 characters.

Run `.\mvnw.cmd test` to check the basic service and token tests.
