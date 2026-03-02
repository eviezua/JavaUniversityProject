# ☕ Coffee Shop Pro Management System

A full-stack Spring Boot application for managing a modern coffee shop. This system allows customers to create complex multi-item orders, provides a live dashboard for baristas, a status board for customers, and a management panel for menu administration.

## 🚀 Features

* **Complex Ordering:** Add multiple drinks in different quantities to a single order.
* **Live Barista Board:** Real-time order management with status updates (Pending, Finished, Cancelled).
* **Customer Status Board:** Visual tracking of orders being prepared and those ready for pickup.
* **Menu Management:** Admin panel to create, delete, or update drink prices on the fly.
* **Automated Data Fixture:** Pre-loads a diverse menu of 20 coffee drinks upon initial startup.
* **Responsive UI:** A unified single-page interface divided into functional zones.

## 🛠 Tech Stack

* **Backend:** Java 21, Spring Boot 3, Spring Data JPA
* **Database:** PostgreSQL 15
* **Containerization:** Docker & Docker Compose
* **Frontend:** HTML5, CSS3 (Modern Flex/Grid), JavaScript (Vanilla)
* **Lombok:** For cleaner boilerplate-free code

---

## 🏗 Setup & Installation

### Prerequisites
* Docker and Docker Compose installed.
* JDK 21 (if running the Spring app locally).

### 1. Launch the Database
Run the following command in the root directory to start the PostgreSQL container:
```bash
docker-compose up -d