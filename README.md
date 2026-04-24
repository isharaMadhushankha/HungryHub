# HungryHub

HungryHub is a full-stack food delivery application with:

- A static HTML/CSS/JavaScript frontend
- A Spring Boot REST API backend
- MongoDB for persistence

## Project Structure

```text
HungryHub/
├─ HungryHub-frontend/   # Static web client
└─ HungryHubServer/      # Spring Boot backend API
```

## Features

- User registration and login
- Restaurant browsing and search
- Menu browsing by restaurant
- Cart management (localStorage)
- Order placement and tracking
- Payment flows:
  - Cash on delivery
  - Card payment (simulated)
  - Online payment (simulated)
- Refund support

## Tech Stack

- Frontend: HTML, CSS, Vanilla JavaScript
- Backend: Java 17, Spring Boot 3.5, Spring Web, Spring Data MongoDB
- Database: MongoDB
- Build Tool: Maven

## Prerequisites

Install the following before running:

- Java 17+
- Maven (optional if you use Maven Wrapper)
- MongoDB running locally on port `27017`

Default backend config:

- Server: `http://localhost:8081`
- MongoDB DB: `food_delivery`

(From `HungryHubServer/src/main/resources/application.properties`.)

## How to Run

### 1. Start MongoDB

Make sure a local MongoDB instance is running.

### 2. Start Backend (Spring Boot)

From the `HungryHubServer` folder:

```bash
# Windows PowerShell
.\mvnw.cmd spring-boot:run

# or (if Maven is installed globally)
mvn spring-boot:run
```

Backend base URL:

- `http://localhost:8081/api`

### 3. Run Frontend

The frontend is static files in `HungryHub-frontend`.

Use any static server (recommended), for example:

```bash
# Python 3 example
cd HungryHub-frontend
python -m http.server 5500
```

Then open:

- `http://localhost:5500/login.html`

## Seeded Demo Data

On startup, the backend seeds:

- Multiple restaurants and menu items
- A demo user (only if no users exist)

Demo login credentials:

- Username: `demo`
- Password: `demo123`

## API Overview

Base URL: `http://localhost:8081/api`

### Users

- `POST /users/register`
- `POST /users/login`
- `GET /users/{id}`
- `PUT /users/{id}`

### Restaurants

- `GET /restaurants`
- `GET /restaurants/{id}`
- `GET /restaurants/search?keyword=...`
- `GET /restaurants/cuisine?type=...`
- `GET /restaurants/open`

### Menu

- `GET /menu/restaurant/{restaurantId}`
- `GET /menu/restaurant/{restaurantId}/all`
- `GET /menu/{id}`

### Orders

- `POST /orders`
- `GET /orders/user/{userId}`
- `GET /orders/{id}`
- `PATCH /orders/{id}/status`
- `PATCH /orders/{id}/cancel`

### Payments

- `POST /payments/cash`
- `POST /payments/card`
- `POST /payments/online`
- `PATCH /payments/confirm-cash/{orderId}`
- `POST /payments/refund/{orderId}`
- `GET /payments/order/{orderId}`
- `GET /payments/user/{userId}`

## Notes

- CORS is configured to allow all origins for `/api/**`.
- Authentication is basic and handled by login response data on the client.
- Card and online payments are simulated logic for development/testing.

## Troubleshooting

- If frontend cannot connect to backend:
  - Ensure backend is running on port `8081`
  - Ensure frontend uses `http://localhost:8081/api` (see `HungryHub-frontend/js/api.js`)
- If backend fails to start:
  - Check MongoDB is running
  - Check Java version is 17+

## License

This project currently does not define a license.
