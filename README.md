# BloodBridge — Java Full Stack project

A student-project starter for blood donor discovery and blood-request tracking. Stack: React + Vite + Bootstrap, Java 17 + Spring Boot + Spring Data JPA, MySQL.

## Features included
- Responsive red-and-white homepage and navigation
- Register donor (name, email, phone, blood group, city, availability)
- Search available donors by blood group and city
- Submit blood requests and list/track their statuses
- REST API validation, duplicate donor email check, and basic CORS configuration
- MySQL persistence through Spring Data JPA

## Requirements
- Java 17 or later
- Maven 3.9+ (or use your IDE's Maven support)
- Node.js 20+ and npm
- MySQL 8.x

## 1. Create the database
Run in MySQL Workbench or the MySQL command line:

```sql
CREATE DATABASE bloodbridge;
```

## 2. Configure the backend
Edit `backend/src/main/resources/application.properties`. Set `spring.datasource.username` and `spring.datasource.password` to your local MySQL credentials. The default password is intentionally `change_me`; replace it before running.

From a terminal:

```bash
cd backend
mvn spring-boot:run
```

The API should start at `http://localhost:8080`. JPA creates/updates the `donors` and `blood_requests` tables automatically for local development (`ddl-auto=update`).

## 3. Run the frontend
Open a second terminal:

```bash
cd frontend
npm install
npm run dev
```

Open `http://localhost:5173`.

If your API runs somewhere other than `http://localhost:8080/api`, create `frontend/.env` with:

```env
VITE_API_URL=http://localhost:8080/api
```

Restart the Vite dev server after changing `.env`.

## API endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/donors` | List donors |
| GET | `/api/donors/search?bloodGroup=O%2B&city=Bhopal` | Search available donors; filters optional |
| POST | `/api/donors` | Register donor (JSON body) |
| PATCH | `/api/donors/{id}/availability?available=false` | Update donor availability |
| GET | `/api/requests` | List requests, newest first |
| POST | `/api/requests` | Create a blood request (JSON body) |
| PATCH | `/api/requests/{id}/status?status=IN_PROGRESS` | Update status (`OPEN`, `IN_PROGRESS`, `FULFILLED`, `CANCELLED`) |

Example donor JSON:

```json
{
  "fullName": "Asha Sharma",
  "email": "asha@example.com",
  "phone": "9876543210",
  "bloodGroup": "O+",
  "city": "Bhopal",
  "available": true
}
```

Example blood request JSON:

```json
{
  "patientName": "Ravi Kumar",
  "bloodGroup": "O+",
  "units": 2,
  "hospital": "City Hospital",
  "city": "Bhopal",
  "contactPhone": "9876543210",
  "urgency": "Urgent"
}
```

## Project structure

```text
BloodBridge/
├── README.md
├── backend/
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/bloodbridge/
│       │   ├── BloodBridgeApplication.java
│       │   ├── config/WebConfig.java
│       │   ├── controller/DonorController.java
│       │   ├── controller/BloodRequestController.java
│       │   ├── model/Donor.java
│       │   ├── model/BloodRequest.java
│       │   ├── repository/DonorRepository.java
│       │   └── repository/BloodRequestRepository.java
│       └── resources/application.properties
└── frontend/
    ├── package.json
    ├── vite.config.js
    ├── index.html
    └── src/
        ├── main.jsx
        ├── App.jsx
        └── styles.css
```

## Important scope and safety notes
- This is an educational starter, not a production healthcare system. It does **not** implement login, role-based authorization, donor identity/eligibility verification, real-time notifications, geospatial distance matching, or automatic donor alerts yet.
- Do not use it to coordinate a real emergency. Users should contact hospitals and local emergency services for urgent needs.
- Before production, add Spring Security authentication/authorization, consent and privacy controls, rate limiting, audit logs, HTTPS, secrets management, stronger phone validation, and appropriate data retention policies. Never expose personal donor contact details publicly without informed consent.
- Donor compatibility and eligibility must be confirmed by qualified medical staff; the app's blood-group filter is only a basic directory search.
