# 🏥 Clinic Appointment Management System

A Spring Boot application to manage doctors, patients, and appointments using in-memory data storage (H2) and Swagger UI for testing.

![Java](https://img.shields.io/badge/Java-21-blue.svg)
![SpringBoot](https://img.shields.io/badge/SpringBoot-2.7.10-brightgreen)
![Swagger](https://img.shields.io/badge/Swagger-UI-blueviolet)
![License](https://img.shields.io/badge/License-MIT-yellow)

---

## 📋 Features

- Add, view, and manage Doctors
- Register Patients
- Book Appointments (with available slot validation)
- Fetch Appointments by Doctor
- Auto-generated REST APIs via Swagger UI

---

## 🚀 Technologies Used

- Java 21
- Spring Boot 2.7.10
- H2 In-Memory Database
- Swagger OpenAPI (v1.7.0)
- Maven

---

## 🛠️ How to Run

```bash
# Clean and build the project
mvn clean install

# Run the Spring Boot application
mvn spring-boot:run
```
---
### 🌐 Swagger UI

Once the app is running, open this in your browser:
http://localhost:8080/swagger-ui.html

---
## 🌱 Sample Data (for Testing)

### 👨‍⚕️ Doctor
<details> <summary>📄 JSON</summary>
  
  ```bash
{
  "name": "Dr. Ankit Yadav",
  "specialization": "Cardiologist",
  "availableSlots": ["2025-08-03T10:00:00", "2025-08-03T11:00:00"]
}
```
</details>


### 👩‍🦰 Patient

<details> <summary>📄 JSON</summary>
  
  ```bash
{
  "name": "Ravi Verma",
  "age": 30,
  "gender": "Male"
}
```
</details>

### 📅 Appointment
<details> <summary>📄 JSON</summary>

```bash
{
  "doctorId": 1,
  "patientId": 1,
  "slot": "2025-08-03T10:00:00"
}
```
</details>

---
## 🗺️ ER Diagram

```bash
  ┌───────────┐         ┌──────────────┐         ┌──────────────┐
  │  Doctor   │         │  Appointment │         │   Patient    │
  └───────────┘         └──────────────┘         └──────────────┘
       id  ◄──────────── doctorId                   id
       name             patientId ─────────────►    name
       specialization   slot (timestamp)           age
       availableSlots                              gender
```
---
## 📸 Screenshots


#### 🌐 Swagger UI
![Swagger](screenshots/swagger-ui.png)

#### 📝 Add Doctor
![Add Doctor](screenshots/doctor-post.png)

#### 📅 Book Appointment
![Book Appointment](screenshots/appointment-post.png)

---

## 📂 Project Structure

```bash
src
└── main
    └── java
        └── com.example.clinic
            ├── controller
            ├── service
            ├── model
            ├── dto
            ├── repository
            └── ClinicApp.java
```
---

## 📄 License
This project is licensed under the MIT License.

---

## 🔗 Connect with Developer

Ankit Yadav : [![LinkedIn](https://img.shields.io/badge/LinkedIn-blue?logo=linkedin&logoColor=white)](https://www.linkedin.com/in/ankit-yadav-063216265/)


📬 Email: a.k.chaudhary9838@gmail.com


