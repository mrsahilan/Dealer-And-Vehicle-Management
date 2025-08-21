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


<img width="1919" height="1036" alt="image" src="https://github.com/user-attachments/assets/5c082eee-edeb-4669-a719-80f58b35d323" />

<img width="1919" height="1030" alt="image" src="https://github.com/user-attachments/assets/9412985e-ece7-49d4-822a-a524ee9ae964" />

<img width="1919" height="1033" alt="image" src="https://github.com/user-attachments/assets/44fb6cc9-8567-42a3-87d2-0f7e400a4bdf" />

<img width="1919" height="1032" alt="image" src="https://github.com/user-attachments/assets/6fa4937a-d197-4f5d-9a2e-0f93d529b2e9" />

<img width="1919" height="1027" alt="image" src="https://github.com/user-attachments/assets/54fa1f71-e958-4882-ac46-8c6b111f52c5" />

<img width="1919" height="1037" alt="image" src="https://github.com/user-attachments/assets/6775b444-0aaf-4000-9b2e-26091ae37f3c" />

<img width="1919" height="1038" alt="image" src="https://github.com/user-attachments/assets/4edc3cbe-0421-452b-a642-37f1c8e509e8" />

<img width="1919" height="806" alt="image" src="https://github.com/user-attachments/assets/2768e708-9156-4ad1-b94e-202cf98f88b7" />

<img width="1919" height="1028" alt="image" src="https://github.com/user-attachments/assets/9d2ccc04-5731-48b4-914a-2f8967299a31" />

<img width="1919" height="1034" alt="image" src="https://github.com/user-attachments/assets/c85d1f5b-7447-4900-8653-091309da7921" />


