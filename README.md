# 🛒 E-Commerce Web Application

## 📌 Project Description
This is a full-stack web application built using React (frontend) and Spring Boot (backend).  
The application allows users to view products and supports role-based access control.

---

## 🚀 Features

- User Login System
- Role-Based Access Control (Admin & User)
- Product Listing
- Add Products (Admin only)
- REST API using Spring Boot
- React Frontend Integration
- H2 In-Memory Database

---

## 👥 User Roles

### 🔹 Admin
- Can add products
- Can manage product data

### 🔹 User
- Can only view products

---

## 🧰 Tech Stack

### Frontend
- React
- Axios
- HTML, CSS, JavaScript

### Backend
- Spring Boot
- Spring Security
- Spring Data JPA
- H2 Database

---

## ▶️ How to Run

### 🔧 Backend

```bash
cd backend
mvn spring-boot:run
BACKEND RUNS ON : http://localhost:8080
FRONTEND : cd frontend
npm install
npm start
FRONTEND RUNS ON : http://localhost:3000
ADD PRODUCT : {
  "name": "Laptop",
  "price": 50000
}
AUTHOR : 
---

# 💾 STEP 3: Save & Push

After saving:

```bash id="r3"
git add .
git commit -m "Added README"
git push
