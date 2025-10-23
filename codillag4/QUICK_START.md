# Quick Setup & Verification Guide

## 1️⃣ Database Setup (5 minutes)

```sql
-- Open MySQL Workbench or Command Line
CREATE DATABASE edurent_db;

-- Verify database was created
SHOW DATABASES;

-- After running the app, verify tables
USE edurent_db;
SHOW TABLES;
-- You should see: rental, transaction

-- Check table structure
DESCRIBE transaction;
DESCRIBE rental;
```

## 2️⃣ Update application.properties

**If your MySQL has a password:**
```properties
spring.datasource.password=your_mysql_password_here
```

**If using different username:**
```properties
spring.datasource.username=your_username
```

## 3️⃣ Start Application

```powershell
cd c:\Users\andre\OneDrive\Documents\Projects\ERD_L10\codillag4
.\mvnw.cmd spring-boot:run
```

**Wait for:** `Started Codillag4Application in X seconds`

## 4️⃣ Quick Postman Test (2 minutes)

### Test 1: Create Transaction
- **POST** `http://localhost:8080/api/transactions`
- **Body:** 
```json
{"rentalId":1,"productId":101,"transactionType":"Payment","transactionDate":"2025-10-22","totalAmount":750.50}
```

### Test 2: Get All Transactions
- **GET** `http://localhost:8080/api/transactions`

### Test 3: Create Rental
- **POST** `http://localhost:8080/api/rentals`
- **Body:**
```json
{"productId":201,"renterId":5,"renterStartDate":"2025-10-22","renterEndDate":"2025-11-22","rentalPrice":1500.00}
```

### Test 4: Get All Rentals
- **GET** `http://localhost:8080/api/rentals`

## ✅ Success Indicators

1. Application starts without crashing
2. Tables are auto-created in database
3. POST requests return **201 Created**
4. GET requests return **200 OK** with data
5. PUT requests return **200 OK** with updated data
6. DELETE requests return **204 No Content**

## ❌ If Something Goes Wrong

### Problem: Can't connect to database
```
Access denied for user 'root'@'localhost'
```
**Fix:** Update password in `application.properties`

### Problem: Port already in use
```
Port 8080 is already in use
```
**Fix:** Kill the process or change port in `application.properties`:
```properties
server.port=8081
```

### Problem: 404 Not Found
**Fix:** 
- Check URL spelling
- Make sure app is running
- Use `http://` not `https://`

### Problem: Tables not created
**Fix:** Check application logs for errors. Make sure database exists.

## 📋 Complete API Endpoint List

### Transaction Endpoints:
```
POST   /api/transactions              - Create
GET    /api/transactions              - Get All
GET    /api/transactions/{id}         - Get By ID
PUT    /api/transactions/{id}         - Update
DELETE /api/transactions/{id}         - Delete
GET    /api/transactions/rental/{id}  - Get by Rental ID
GET    /api/transactions/product/{id} - Get by Product ID
GET    /api/transactions/type/{type}  - Get by Type
```

### Rental Endpoints:
```
POST   /api/rentals              - Create
GET    /api/rentals              - Get All
GET    /api/rentals/{id}         - Get By ID
PUT    /api/rentals/{id}         - Update
DELETE /api/rentals/{id}         - Delete
GET    /api/rentals/product/{id} - Get by Product ID
GET    /api/rentals/renter/{id}  - Get by Renter ID
```

## 🎯 What Your Professor Will Check

1. ✅ Both entities implemented (Transaction & Rental)
2. ✅ Full CRUD operations working
3. ✅ Can create records via POST
4. ✅ Can retrieve records via GET
5. ✅ Can update records via PUT
6. ✅ Can delete records via DELETE
7. ✅ Data persists in MySQL database
8. ✅ Proper REST API responses

**You have ALL of these!** ✨
