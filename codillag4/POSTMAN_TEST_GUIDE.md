# Postman Testing Guide - CRUD Operations

## Base URL
```
http://localhost:8080
```

---

## Transaction Entity - Complete CRUD Test

### 1. CREATE (POST) - Create a new transaction
**Method:** `POST`  
**URL:** `http://localhost:8080/api/transactions`  
**Headers:**
- Content-Type: `application/json`

**Body (raw JSON):**
```json
{
    "rentalId": 1,
    "productId": 101,
    "transactionType": "Payment",
    "transactionDate": "2025-10-22",
    "totalAmount": 750.50
}
```

**Expected Response:** Status `201 Created`
```json
{
    "transactionId": 1,
    "rentalId": 1,
    "productId": 101,
    "transactionType": "Payment",
    "transactionDate": "2025-10-22",
    "totalAmount": 750.50
}
```

---

### 2. READ (GET) - Get transaction by ID
**Method:** `GET`  
**URL:** `http://localhost:8080/api/transactions/1`  
**Headers:** None required

**Expected Response:** Status `200 OK`
```json
{
    "transactionId": 1,
    "rentalId": 1,
    "productId": 101,
    "transactionType": "Payment",
    "transactionDate": "2025-10-22",
    "totalAmount": 750.50
}
```

---

### 3. UPDATE (PUT) - Update the transaction
**Method:** `PUT`  
**URL:** `http://localhost:8080/api/transactions/1`  
**Headers:**
- Content-Type: `application/json`

**Body (raw JSON):**
```json
{
    "rentalId": 1,
    "productId": 101,
    "transactionType": "Refund",
    "transactionDate": "2025-10-23",
    "totalAmount": 800.00
}
```

**Expected Response:** Status `200 OK`
```json
{
    "transactionId": 1,
    "rentalId": 1,
    "productId": 101,
    "transactionType": "Refund",
    "transactionDate": "2025-10-23",
    "totalAmount": 800.00
}
```

---

### 4. DELETE (DELETE) - Delete the transaction
**Method:** `DELETE`  
**URL:** `http://localhost:8080/api/transactions/1`  
**Headers:** None required

**Expected Response:** Status `204 No Content` (empty body)

---

---

## Rental Entity - Complete CRUD Test

### 1. CREATE (POST) - Create a new rental
**Method:** `POST`  
**URL:** `http://localhost:8080/api/rentals`  
**Headers:**
- Content-Type: `application/json`

**Body (raw JSON):**
```json
{
    "productId": 201,
    "renterId": 5,
    "renterStartDate": "2025-10-22",
    "renterEndDate": "2025-11-22",
    "rentalPrice": 1500.00
}
```

**Expected Response:** Status `201 Created`
```json
{
    "rentalId": 1,
    "productId": 201,
    "renterId": 5,
    "renterStartDate": "2025-10-22",
    "renterEndDate": "2025-11-22",
    "rentalPrice": 1500.00
}
```

---

### 2. READ (GET) - Get rental by ID
**Method:** `GET`  
**URL:** `http://localhost:8080/api/rentals/1`  
**Headers:** None required

**Expected Response:** Status `200 OK`
```json
{
    "rentalId": 1,
    "productId": 201,
    "renterId": 5,
    "renterStartDate": "2025-10-22",
    "renterEndDate": "2025-11-22",
    "rentalPrice": 1500.00
}
```

---

### 3. UPDATE (PUT) - Update the rental
**Method:** `PUT`  
**URL:** `http://localhost:8080/api/rentals/1`  
**Headers:**
- Content-Type: `application/json`

**Body (raw JSON):**
```json
{
    "productId": 201,
    "renterId": 5,
    "renterStartDate": "2025-10-22",
    "renterEndDate": "2025-12-22",
    "rentalPrice": 2000.00
}
```

**Expected Response:** Status `200 OK`
```json
{
    "rentalId": 1,
    "productId": 201,
    "renterId": 5,
    "renterStartDate": "2025-10-22",
    "renterEndDate": "2025-12-22",
    "rentalPrice": 2000.00
}
```

---

### 4. DELETE (DELETE) - Delete the rental
**Method:** `DELETE`  
**URL:** `http://localhost:8080/api/rentals/1`  
**Headers:** None required

**Expected Response:** Status `204 No Content` (empty body)

---

---

## Additional Endpoints to Test

### Get All Transactions
**Method:** `GET`  
**URL:** `http://localhost:8080/api/transactions`

### Get All Rentals
**Method:** `GET`  
**URL:** `http://localhost:8080/api/rentals`

### Get Transactions by Rental ID
**Method:** `GET`  
**URL:** `http://localhost:8080/api/transactions/rental/1`

### Get Rentals by Product ID
**Method:** `GET`  
**URL:** `http://localhost:8080/api/rentals/product/201`

---

## Testing Order (Recommended)

1. **Start your Spring Boot application**
2. **For Transaction:**
   - POST to create transaction
   - GET to retrieve it
   - PUT to update it
   - GET again to verify update
   - DELETE to remove it
   - GET to verify deletion (should return 404)

3. **For Rental:**
   - POST to create rental
   - GET to retrieve it
   - PUT to update it
   - GET again to verify update
   - DELETE to remove it
   - GET to verify deletion (should return 404)

---

## Notes
- Make sure MySQL database `edurent_db` is created and running
- Application should be running on port 8080
- The ID in the response may vary depending on your database state
- Adjust IDs in URLs based on actual created records
