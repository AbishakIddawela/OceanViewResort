# 🌊 Ocean View Resort – Distributed Online Room Reservation System

> **Level 6 Academic Project** | Java EE | Servlet API | JDBC | MySQL | JUnit 5

[![Java](https://img.shields.io/badge/Java-17-orange?logo=java)](https://www.java.com)
[![Servlet API](https://img.shields.io/badge/Servlet-Jakarta%20EE%209-blue)](https://jakarta.ee)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?logo=mysql)](https://www.mysql.com)
[![JUnit](https://img.shields.io/badge/JUnit-5.10-green?logo=junit5)](https://junit.org/junit5/)
[![License](https://img.shields.io/badge/License-Academic-yellow)](LICENSE)

---

## 📋 Project Overview

**Ocean View Resort** is a popular beachside hotel in Galle, Sri Lanka. This system computerises their room reservation process, eliminating manual booking conflicts and delays. Each guest receives a unique reservation number, and staff can manage all bookings through a secure web interface.

### System Capabilities
| Feature | Description |
|---|---|
| 🔐 User Authentication | Secure login with SHA-256 password hashing |
| ➕ Add Reservation | Register guests with full booking details |
| 🔍 Display Reservation | Retrieve and view booking information |
| 💳 Calculate Bill | Compute total cost using Strategy billing pattern |
| 🗑️ Cancel Reservation | Soft-cancel reservations (audit trail preserved) |
| 📊 All Reservations | Full report of active bookings |
| ❓ Help Section | Staff usage guide |

---

## 🏗️ Architecture – 3-Tier Design

```
┌──────────────────────────────────────────────────┐
│         PRESENTATION TIER                        │
│   Servlets (8) + JSP Pages (9) + CSS            │
│   Session Management + Input Validation          │
├──────────────────────────────────────────────────┤
│         BUSINESS TIER                            │
│   Services → ReservationFacade (Facade Pattern)  │
│   BillingService → Strategy Pattern              │
│   ReservationService + UserService               │
├──────────────────────────────────────────────────┤
│         DATA ACCESS TIER                         │
│   DAO Interfaces + JDBC Implementations          │
│   DAOFactory (Factory Pattern)                   │
│   DBConnectionPool (Singleton Pattern)           │
│   MySQL Database                                 │
└──────────────────────────────────────────────────┘
```

---

## 🎨 Design Patterns Implemented

| Pattern | Category | Class | Purpose |
|---|---|---|---|
| **Singleton** | Creational | `DBConnectionPool` | Single DB connection instance |
| **Factory** | Creational | `DAOFactory` | Decoupled DAO instantiation |
| **Facade** | Structural | `ReservationFacade` | Unified service entry point for Servlets |
| **Strategy** | Behavioral | `BillingStrategy` + 3 impls | Runtime billing calculation per room type |

### Strategy Pattern – Billing

```
BillingStrategy <<interface>>
    ├── StandardRoomBillingStrategy  → Rs. 10,000/night
    ├── DeluxeRoomBillingStrategy    → Rs. 15,000/night
    └── SuiteRoomBillingStrategy     → Rs. 25,000/night
```

---

## 📦 Java Collections Used

| Collection | Location | Justification |
|---|---|---|
| `ArrayList<Reservation>` | `ReservationDAOImpl.findAll()` | Ordered, dynamic-size result set |
| `HashMap<String, BillingStrategy>` | `BillingServiceImpl` | O(1) strategy selection by room type |
| `TreeMap<Integer, Reservation>` | `findByGuestName()` | Auto-sorted by reservation number |
| `HashSet<String>` | `ReservationServiceImpl` | O(1) room type validation lookup |

---

## 🗄️ Database Schema

```sql
ocean_view_resort
├── users         (id, username, password_hash, role, full_name, is_active)
├── rooms         (id, room_type, rate_per_night, description, is_available)
└── reservations  (id, reservation_number, guest_name, address, contact_number,
                   room_type, check_in_date, check_out_date, total_amount, status)
```

---

## 🧪 Testing – JUnit 5

| Test Class | Tests | Coverage Area |
|---|---|---|
| `ReservationModelTest` | 9 | Model constructors, equals, hashCode |
| `BillingStrategyTest` | 10 | Strategy pattern, rates, edge cases |
| `BillingServiceTest` | 6 | Service + tax computation |
| `UserAuthTest` | 6 | SHA-256 hashing, null guards |
| `ReservationServiceTest` | 8 | Business rule validation |
| **Total** | **39** | **~75%+ coverage** |

Run all tests:
```bash
mvn test
```

---

## 🚀 Setup & Deployment

### Prerequisites
- Java 17+ (JDK)
- Apache Maven 3.8+
- Apache Tomcat 10.x
- MySQL 8.0+

### Step 1 – Database Setup
```sql
-- Run in MySQL Workbench or CLI:
mysql -u root -p < sql/ocean_view_resort.sql
```

### Step 2 – Configure DB Connection
Edit `DBConnectionPool.java`:
```java
private static final String DB_URL      = "jdbc:mysql://localhost:3306/ocean_view_resort";
private static final String DB_USER     = "root";
private static final String DB_PASSWORD = "your_password";  // Update this
```

### Step 3 – Build Project
```bash
mvn clean package
```

### Step 4 – Deploy to Tomcat
Copy the generated WAR to Tomcat's webapps folder:
```bash
copy target\OceanViewResort.war C:\tomcat\webapps\
```
Or use IntelliJ → Run → Edit Configurations → Tomcat Server → Deploy WAR.

### Step 5 – Access Application
```
http://localhost:8080/OceanViewResort/
```

### Default Login Credentials
| Username | Password | Role |
|---|---|---|
| admin | admin123 | ADMIN |
| staff001 | staff123 | STAFF |

---

## 📁 Project Structure

```
OceanViewResort1/
├── pom.xml                                  ← Maven WAR build config
├── sql/
│   └── ocean_view_resort.sql               ← Database schema + seed data
├── src/
│   ├── main/
│   │   ├── java/com/oceanview/
│   │   │   ├── model/                      ← Reservation, User, Room, Bill
│   │   │   ├── dao/                        ← DAO interfaces
│   │   │   │   └── impl/                   ← JDBC implementations
│   │   │   ├── service/                    ← Service interfaces
│   │   │   │   ├── impl/                   ← Business logic
│   │   │   │   ├── strategy/               ← Billing Strategy pattern
│   │   │   │   └── facade/                 ← Facade pattern
│   │   │   ├── servlet/                    ← 8 Servlet classes
│   │   │   ├── factory/                    ← DAOFactory
│   │   │   └── util/                       ← DBConnectionPool (Singleton)
│   │   └── webapp/
│   │       ├── WEB-INF/web.xml             ← Deployment descriptor
│   │       ├── css/style.css               ← Ocean glassmorphism styles
│   │       └── *.jsp                       ← 9 JSP view pages
│   └── test/
│       └── java/com/oceanview/             ← 5 JUnit test classes (39 tests)
└── README.md
```

---

## 🔱 SOLID Principles Applied

| Principle | Evidence |
|---|---|
| **S** – Single Responsibility | Each class has one purpose (DAOs only do DB, Services only do business logic) |
| **O** – Open/Closed | New room types added via new Strategy class, zero existing code change |
| **L** – Liskov Substitution | All BillingStrategy implementations are interchangeable |
| **I** – Interface Segregation | Separate DAOs per entity (Reservation, User, Room) |
| **D** – Dependency Inversion | Servlets depend on interfaces (via Facade/Factory), not concrete classes |

---

## 📌 Git Workflow

```
main           ← Stable production code
feature/dao    ← DAO layer development
feature/service ← Service + patterns
feature/servlets ← Servlet layer
feature/ui     ← JSP views
feature/tests  ← JUnit test suite
```

**Version**: `v1.0.0` (major.minor.patch)

---

## 👨‍💻 Author

**Ocean View Resort Development Team**  
Level 6 Academic Project | Java EE Fundamentals  
Galle, Sri Lanka 🇱🇰

---

*This system demonstrates industry-standard Java EE fundamentals including 3-tier architecture, design patterns, JDBC/MySQL, Servlet API, and JUnit 5 – without any backend frameworks.*
