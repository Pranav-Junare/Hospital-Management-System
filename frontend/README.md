# Hospital Management Frontend

A barebones React page that confirms connectivity with the Spring Boot API by loading patient, doctor, and appointment records.

## Run

Start the backend first from the `backend` folder:

```powershell
./mvnw spring-boot:run
```

Then from this folder install dependencies and start the frontend:

```powershell
npm install
npm run dev
```

Open the local Vite URL printed in the terminal. The development server forwards `/api` requests to `http://localhost:8080`.
