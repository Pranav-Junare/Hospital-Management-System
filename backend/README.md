# Hospital Management API

A small Spring Boot REST API for managing patients, doctors, and appointments.

## Run

The application uses the MySQL settings in `src/main/resources/application.properties`. Start MySQL and create the `hospitalSystem` database, or set `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` to your database connection details. Then run the app from this folder:

```powershell
./mvnw spring-boot:run
```

The API listens on `http://localhost:8080`.

## Endpoints

Patients and doctors support `GET` collection, `GET /{id}`, `POST`, `PUT /{id}`, and `DELETE /{id}`:

- `/api/patients`
- `/api/doctors`

Appointments support the same operations at `/api/appointments`. Create and update requests use patient and doctor IDs:

```json
{
  "patientId": 1,
  "doctorId": 1,
  "appointmentTime": "2026-12-20T10:30:00",
  "reason": "Routine checkup"
}
```

Example patient:

```json
{
  "name": "Alex Morgan",
  "dateOfBirth": "1990-05-12",
  "phone": "555-0100",
  "email": "alex@example.com"
}
```

Example doctor:

```json
{
  "name": "Dr. Jordan Lee",
  "specialty": "Cardiology",
  "phone": "555-0130"
}
```

Invalid request fields return HTTP 400, and missing records return HTTP 404.
