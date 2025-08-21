# Dealer & Vehicle Management API + Payment Gateway Simulation

## **Overview**
This project is part of a backend developer assignment.
It provides RESTful APIs to manage **Dealers** and **Vehicles** using **Spring Boot**, **Spring Data JPA**, and **MySQL**. 
Additionally, it simulates dealer subscription payments, including **auto-status updates after 5 seconds**.

---

## **Tech Stack**
- **Java**: 21
- **Spring Boot**: 3.4.5
- **Spring Data JPA**
- **MySQL** (Database)
- **Lombok** (Code simplification)
- **Postman / Swagger** (API testing)

---

## **Features**
### **Task 1 — Dealer & Vehicle Management**
--> Create, Read, Update, and Delete (CRUD) operations for Dealers  
--> CRUD operations for Vehicles  
--> API to fetch **vehicles belonging to PREMIUM dealers only**  
--> Entity relationships using JPA (Dealer <-> Vehicle)  
--> MySQL schema auto-generated via Hibernate

### **Task 2 — Payment Gateway Simulation**
--> '/payment/initiate' → Accepts 'dealerId', 'amount', and 'method' (UPI/Card/Cash/NetBanking)  
--> Save payment with **status = PENDING**  
--> After **5 seconds**, status auto-updates to **SUCCESS** *(simulated callback)*  

---

## **Database Schema**
### **Dealer Table**
| Column            | Type      | Description              |
|------------------|-----------|------------------------|
| id               | BIGINT    | Primary Key            |
| name             | VARCHAR   | Dealer Name            |
| email            | VARCHAR   | Dealer Email           |
| subscriptionType | ENUM      | BASIC / PREMIUM        |

### **Vehicle Table**
| Column    | Type    | Description          |
|-----------|---------|----------------------|
| id       | BIGINT  | Primary Key         |
| dealerId | BIGINT  | FK → Dealer ID      |
| model    | VARCHAR | Vehicle Model       |
| price    | DECIMAL | Vehicle Price       |
| status   | ENUM    | AVAILABLE / SOLD   |

### **Payment Table**
| Column   | Type    | Description          |
|----------|---------|----------------------|
| id      | BIGINT  | Primary Key         |
| dealerId| BIGINT  | FK → Dealer ID      |
| amount  | DECIMAL | Payment Amount     |
| method  | VARCHAR | UPI / Card / NetBanking |
| status  | ENUM    | PENDING / SUCCESS  |

---

## **API Endpoints**
### **Dealer APIs**
| Method | Endpoint         | Description          |
|--------|------------------|----------------------|
| POST   | `/dealers`   | Create dealer       |
| GET    | `/dealers`   | Get all dealers    |
| GET    | `/dealers/{id}` | Get dealer by ID |
| PUT    | `/dealers/{id}` | Update dealer    |
| DELETE | `/dealers/{id}` | Delete dealer    |

### **Vehicle APIs**
| Method | Endpoint         | Description           |
|--------|------------------|-----------------------|
| POST   | `/vehicles`  | Create vehicle       |
| GET    | `/vehicles`  | Get all vehicles    |
| GET    | `/vehicles/premium` | Vehicles for PREMIUM dealers |
| PUT    | `/vehicles/{id}` | Update vehicle   |
| DELETE | `/vehicles/{id}` | Delete vehicle   |

### **Payment APIs**
| Method | Endpoint             | Description                       |
|--------|----------------------|----------------------------------|
| POST   | `/payments/initiate` | Start payment process       |
| GET    | `/payments/{id}`     | Get payment status by ID   |

---

## **Postman / Swagger**
- Postman Collection included in `/postman/DealerVehicleAPI.postman_collection.json`
- Swagger UI:
  
