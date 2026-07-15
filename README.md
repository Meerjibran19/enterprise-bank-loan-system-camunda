# Enterprise Bank Loan Application System

## Overview

The Enterprise Bank Loan Application System is a workflow automation project developed using Camunda BPM 7 and Spring Boot. It automates the complete loan approval lifecycle, from customer application submission to manager approval and email notification.

---

## Features

- Loan Application Form
- Loan Validation
- Interest Calculation
- Credit Score Verification
- Document Verification
- Fraud Detection
- Manager Approval
- Loan ID Generation
- Email Notifications
- Loan Approval & Rejection Workflow

---

## Technologies Used

- Java 17
- Spring Boot 3
- Camunda BPM 7
- Maven
- H2 Database
- BPMN 2.0
- REST API

---

## Workflow

```text
Start
  │
  ▼
Submit Loan Application
  │
  ▼
Validate Application
  │
  ▼
Calculate Interest
  │
  ▼
Check Credit Score
  │
  ▼
Approval Gateway
  ├───────────────┐
  ▼               ▼
Verify Documents  Reject Loan
  │               │
  ▼               ▼
Fraud Check     Send Rejection Email
  │               │
  ▼               ▼
Notify Manager   End
  │
  ▼
Manager Approval
  │
  ▼
Generate Loan ID
  │
  ▼
Send Approval Email
  │
  ▼
End
```

---

## Project Structure

```
loan-system
│
├── src/main/java
│   ├── controller
│   ├── delegate
│   ├── external
│   ├── listener
│   ├── service
│   └── repository
│
├── src/main/resources
│   ├── application.properties
│   └── processes
│       └── loan-process.bpmn
│
├── pom.xml
└── README.md
```

---

## Getting Started

### Prerequisites

- Java 17
- Maven
- IntelliJ IDEA
- Camunda BPM 7

### Run the Project

```bash
mvn clean install
mvn spring-boot:run
```

Open:

```
http://localhost:8080
```

Camunda Cockpit:

```
http://localhost:8080/camunda
```

Default Login:

```
Username: demo
Password: demo
```

---

## Future Enhancements

- MySQL Integration
- Docker Deployment
- JWT Authentication
- SMS Notifications
- ERP Integration
- Cloud Deployment

---

## Author

**Meer Jibran**

Software Engineer | Java | Spring Boot | Camunda BPM | Workflow Automation