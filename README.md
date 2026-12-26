# RouteMate

**RouteMate** is a community-based ride-sharing and carpooling platform inspired by BlaBlaCar. It connects people travelling along similar or overlapping routes so riders can share their travel expenses and passengers can find affordable rides.

Unlike basic carpooling apps, RouteMate supports **short, medium, and long-distance journeys**—matching overlapping route segments with intermediate stops rather than relying only on exact source-to-destination matches.

---

## Key Features

- **Unified User Account:** A single `User` account lets anyone act as a **Rider** (offering rides) on one day and a **Passenger** (booking rides) on another—no separate authentication systems.
- **Intelligent Route Matching:** Matches passengers with riders along overlapping routes and ordered intermediate stops (e.g., *Pimple Saudagar → Tathawade* matching a ride from *Wakad → Akurdi*, or *Karad → Pune* matching *Kolhapur → Pune*).
- **Distance-Aware Coverage:**
  - Short-distance commutes (approx. 10–50 km)
  - Medium-distance trips (approx. 50–150 km)
  - Long-distance intercity journeys (150 km+)
- **Proportional Fare Sharing:** Estimates passenger fare transparently based on the distance travelled relative to the total ride distance and expenses:
  > `Passenger Cost = (Passenger Distance / Total Ride Distance) × Total Ride Expense`
- **State-Driven Chatbot Interface:** A rule-based chatbot guides users through **Offer a Ride** and **Book a Ride** flows while keeping all validation, matching, fare calculation, and booking logic in the Spring Boot backend.
- **Safe Booking Lifecycle:** Tracks bookings through `PENDING → ACCEPTED / REJECTED / CANCELLED → COMPLETED` with transactional seat updates to prevent overbooking.
- **Privacy & Security:** JWT authentication, BCrypt password hashing, ownership checks, and contact privacy (personal phone numbers are not exposed in public search results).

---

## Tech Stack

| Layer | Technologies |
| :--- | :--- |
| **Backend** | Java 21, Spring Boot 3.x, Spring Web, Spring Data JPA (Hibernate), Spring Security, JWT, Bean Validation, Lombok, Maven |
| **Database** | MySQL |
| **Frontend** | React.js (Vite), HTML, CSS, JavaScript, Bootstrap / UI Library |
| **Tools** | Spring Tool Suite (STS), VS Code, MySQL Workbench, Postman, Git & GitHub |
| **Planned Integrations** | Google Maps Directions API, Email Notifications, AI-based Chatbot NLU (future) |

---

## Architecture & Project Structure

RouteMate is built as a **modular monolith** with clean separation between backend and frontend, designed so modules can be extracted into microservices later if needed.

```text
RouteMate/
├── backend/
│   └── monolithic/              # Spring Boot 3.x + Java 17 (STS / Maven)
│       ├── src/main/java/com/routemate/
│       │   ├── config/          # Security, JWT, CORS
│       │   ├── controller/      # REST API controllers
│       │   ├── dto/             # request / response DTOs
│       │   ├── entity/          # BaseEntity, User, Vehicle, Ride, RideStop, Booking, Notification, ChatSession
│       │   ├── enums/           # RideStatus, BookingStatus, NotificationType, ChatState
│       │   ├── exception/       # Global exception handling
│       │   ├── repository/      # Spring Data JPA repositories
│       │   ├── service/         # Business logic (impl/)
│       │   └── RoutemateApplication.java
│       ├── src/main/resources/
│       │   └── application.properties
│       └── pom.xml
├── frontend/                    # React + Vite (VS Code)
│   ├── public/
│   ├── src/
│   ├── index.html
│   └── package.json
└── README.md
