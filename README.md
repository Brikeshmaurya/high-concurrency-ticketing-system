# ------------------- High-Concurrency Event Ticketing API ------------------------

A Spring Boot backend application designed to handle high-volume ticket booking requests safely under heavy concurrent traffic.

## 🚀 Problem

When multiple users try to book the last available ticket simultaneously, race conditions can lead to overbooking and inconsistent data.

## 💡 Solution

This project uses **Pessimistic Locking** and **Transactional Processing** to ensure only one booking request can modify ticket availability at a time.

### Booking Flow

1. Lock the event record.
2. Check ticket availability.
3. Book the ticket if available.
4. Commit transaction and release lock.

This guarantees data consistency and prevents overbooking.

## 🛠️ Tech Stack

* Java 17
* Spring Boot
* Spring Data JPA
* Hibernate
* PostgreSQL
* Swagger (OpenAPI)
* Apache JMeter
* Postman API

## ✨ Features

* Thread-safe ticket booking
* Race condition prevention
* Pessimistic database locking
* Transaction management with `@Transactional`
* Global exception handling
* Request validation using `@Valid`
* Swagger API documentation

## 📈 Load Testing Results

**Tool:** Apache JMeter

* Available Tickets: 50
* Concurrent Requests: 1000

### Outcome

* ✅ 50 successful bookings
* ❌ 950 sold-out responses
* ✅ Zero overbooking
* ✅ Data consistency maintained

## ▶️ Run Locally

1. Clone the repository
2. Create a PostgreSQL database
3. Configure database credentials
4. Run the Spring Boot application
5. Open Swagger UI:
   `http://localhost:8080/swagger-ui/index.html`

## 📌 Key Learning

Learned how real-world booking systems handle concurrency, maintain ACID properties, and prevent race conditions under heavy traffic.
