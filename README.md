 Finance Dashboard System (Backend)
 ==================================
 
 Project Highlights
 ------------------        
🔐 JWT Authentication & Authorization
👥 Role-Based Access (**ADMIN, ANALYST, VIEWER**)
💸 Transaction Management (CRUD)
📊 Dashboard API (Income, Expense, Balance)
🔁 DTO ↔ Entity Mapping (Mapper Layer)
🧱 Clean Architecture (Controller → Service → Repository)

Tech Stack
----------

| Layer      | Technology            |
| ---------- | --------------------- |
| Backend    | Spring Boot (Java 21) |
| Security   | Spring Security + JWT |
| Database   | MySQL                 |
| ORM        | Hibernate / JPA       |
| Build Tool | Maven                 |
| Testing    | Postman               |

Architecture
------------
Controller → Service → Mapper → Repository → Database

Layer Responsibilities
----------------------
Controller → Handles HTTP requests
Service → Business logic
Repository → Database interaction
Mapper → Converts DTO ↔ Entity
Security → JWT validation & role checks

🔐 Authentication Flow
----------------------
User Login → Generate JWT → Send Token → Access Protected APIs

Example Header:
Authorization: Bearer <your_token>

👥 Roles & Permissions

| Role    | Access                             |
| ------- | ---------------------------------- |
| ADMIN   | Full access (Users + Transactions) |
| ANALYST | Manage Transactions                |
| VIEWER  | Read-only access                   |

---

📡 API Endpoints
-----------------

🔑 Authentication

POST /auth/register → Register user
POST /auth/login → Get JWT token

👤 User APIs (ADMIN)
--------------------

GET /users
GET /users/{id}
POST /users
PUT /users/{id}
DELETE /users/{id}

💸 Transaction APIs
--------------------

GET /transactions
GET /transactions/{id}
POST /transactions
PUT /transactions/{id}
DELETE /transactions/{id}

📊 Dashboard API 
-----------------
Endpoint:

GET /transactions/dashboard/{userId}
Response Example:
{
  "totalIncome": 25000,
  "totalExpense": 8000,
  "balance": 17000
}

Logic Used:

Balance = Total Income - Total Expense

Purpose:

* Gives financial summary per user
* Used for dashboard UI
* Real-world feature

🔁 DTO Mapping
---------------

Entity → DTO
DTO → Entity

Benefits:

* Secure data handling
* Clean architecture
* Avoid exposing DB structure

 API Testing (Postman)
 ---------------------

Sample Transaction Request:

{
  "amount": 1000,
  "category": "Salary",
  "date": "2026-04-15",
  "notes": "Monthly Salary",
  "type": "INCOME",
  "user": {
    "id": 1
  }
}

⚙️ Setup & Run
---------------

1️⃣ Clone

git clone <your-repo-url>

2️⃣ Configure DB

properties
spring.datasource.url=jdbc:mysql://localhost:3306/financesystem
spring.datasource.username=root
spring.datasource.password=your_password

3️⃣ Run

mvn spring-boot:run

📌 Features Implemented
------------------------

✔ JWT Authentication
✔ Role-Based Authorization
✔ User CRUD APIs
✔ Transaction CRUD APIs
✔ Dashboard Balance Calculation
✔ DTO Mapper Layer
✔ Postman API Testing

Future Enhancements
-------------------
 📊 Advanced Analytics Dashboard
 📈 Monthly Reports
 🌐 React Frontend
 🔔 Notifications

Author
------
Jibi Johny
Backend Developer (Java | Spring Boot)
🔗 GitHub: https://github.com/jibijohny

Recruiter Note
--------------

This project demonstrates:

* Clean backend architecture
* Secure JWT implementation
* Role-based authorization
* Real-world finance logic (Dashboard API)
* Production-ready coding practices

Support
-------

If you like this project:

👉 Give it a ⭐ on GitHub
👉 Share it with others
