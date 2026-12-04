# 🔨 Online Auction System

A Spring Boot-based Online Auction System implementing **automatic proxy bidding**, dynamic bid calculation, and anti-sniping mechanisms. The system allows bidders to specify their maximum bidding amount while automatically managing competitive bids and auction deadlines.

## 📌 Overview

The Online Auction System is designed to simulate the core bidding engine of platforms like eBay.

Instead of manually increasing bids, users submit the maximum amount they are willing to pay. The system automatically calculates the minimum amount required to maintain the lead without revealing the bidder's actual maximum.

It also implements an anti-sniping mechanism that extends the auction deadline when a bid is placed close to the scheduled closing time.

## ✨ Key Features

- **Proxy Bidding:** Automatically places competitive bids on behalf of users.
- **Dynamic Bid Calculation:** Calculates the minimum amount required to beat competing bids.
- **Minimum Bid Increment:** Enforces a minimum increment for every accepted bid.
- **Anti-Sniping Mechanism:** Automatically extends auction deadlines when bids arrive near closing time.
- **Auction Management:** Tracks auction status, current price, highest bidder, and maximum bid.
- **Bid Validation:** Rejects invalid bids, bids below the minimum threshold, and bids on ended auctions.
- **Exception Handling:** Handles invalid auctions and rejected bidding operations.
- **Concurrency Handling:** Ensures consistent bidding operations when multiple users bid simultaneously.

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 22 | Programming Language |
| Spring Boot | Backend Framework |
| Spring Data JPA | Database Operations |
| Hibernate | ORM |
| H2 Database | In-memory Database |
| Maven | Dependency Management |
| REST API | Backend Communication |

## 🏗️ System Architecture

The project follows a layered Spring Boot architecture.

```text
src/main/java/com/example/auction_system/
│
├── entity/
│   ├── Auction.java
│   ├── Bid.java
│   ├── Item.java
│   └── AuctionStatus.java
│
├── service/
│   └── AuctionService.java
│
├── controller/
│
├── repository/
│
├── strategy/
│   ├── BidIncrementStrategy.java
│   └── FixedIncrementStrategy.java
│
├── observer/
│   ├── AuctionObserver.java
│   └── ConsoleAuctionObserver.java
│
├── factory/
│   └── AuctionIdFactory.java
│
├── exception/
│   ├── BidNotAllowedException.java
│   ├── AuctionEndedException.java
│   └── InvalidAuctionException.java
│
└── AuctionSystemApplication.java
```

*Note: The structure represents the intended layered architecture. Adjust package names according to the actual implementation.*

## 🧩 Core Entities

| Entity | Responsibility |
|---|---|
| Item | Stores item details and starting price. |
| Auction | Maintains auction state, highest bidder, current price, and deadline. |
| Bid | Stores bidder information and submitted maximum amount. |
| AuctionStatus | Represents auction lifecycle (ACTIVE, ENDED). |

## 🎯 Design Patterns

The system uses three major design patterns:

### 1. Strategy Pattern
Used for implementing flexible bid increment rules.

- `BidIncrementStrategy`
- `FixedIncrementStrategy`

Allows different increment policies without modifying the core auction service.

### 2. Observer Pattern
Used for handling auction lifecycle events.

- Bid placed
- Bid rejected
- Auction extended
- Auction ended

Observers receive notifications whenever these events occur.

### 3. Factory Pattern
Used for centralized ID generation.

- `nextAuctionId()`
- `nextBidId()`

Ensures consistent ID generation for auctions and bids.

## ⚙️ Proxy Bidding Logic

The bidding engine follows these rules:

1. Validate whether the auction exists and is active.
2. Calculate the minimum acceptable bid.
3. Reject bids that do not satisfy the minimum increment.
4. Reject duplicate bids from the current highest bidder.
5. Compare the new bidder's maximum amount with the current leader's maximum.
6. Update the highest bidder and displayed price accordingly.
7. Trigger auction notifications.
8. Extend the deadline if the bid arrives within the anti-sniping window.

### Example

Consider an auction with a starting price of ₹100 and a minimum increment of ₹5.

| Bidder | Maximum Bid | Result |
|---|---:|---|
| Alice | ₹150 | Becomes leader |
| Bob | ₹120 | Alice remains leader, price becomes ₹125 |
| Carol | ₹200 | Carol becomes leader, price becomes ₹155 |
| Dave | ₹250 | Dave becomes leader, price becomes ₹205 |

The actual maximum bid remains private.

## ⏳ Anti-Sniping Mechanism

To prevent last-second bidding, the system implements an automatic deadline extension.

Default configuration:

| Parameter | Value |
|---|---:|
| Anti-Snipe Window | 5 time units |
| Extension Duration | 10 time units |

Whenever an accepted bid arrives within the configured anti-sniping window, the auction deadline is extended.

## 🗄️ Database Design

The system uses an H2 in-memory database during development.

Core database entities:

- Item
- Auction
- Bid

Relationships:

- One Item is associated with one Auction.
- One Auction can have multiple Bids.
- Multiple Bids can belong to one Bidder.

Hibernate/JPA manages entity persistence and database interactions.

## 🚀 Getting Started

### Prerequisites

Make sure you have installed:

- Java JDK 22
- Maven
- IntelliJ IDEA (recommended)

### 1. Clone the Repository

```bash
git clone <YOUR_REPOSITORY_URL>
```

### 2. Navigate to Project Directory

```bash
cd auction-system
```

### 3. Build the Project

```bash
mvn clean install
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

The Spring Boot application will start on:

```text
http://localhost:8080
```

## 🧪 Testing

The system should be tested against the following scenarios:

- First bid placed successfully.
- New bidder takes the lead.
- Existing leader maintains the lead.
- Bid below minimum increment is rejected.
- Invalid auction ID is rejected.
- Bidding after auction expiration is rejected.
- Late bid triggers deadline extension.
- Concurrent bids maintain consistent auction state.

## 🔮 Future Enhancements

- JWT-based authentication and authorization.
- User registration and bidder profiles.
- REST APIs for auction and bid management.
- Real-time bid updates using WebSockets.
- Persistent database integration using MySQL or PostgreSQL.
- Email and push notifications.
- Payment gateway integration.
- Auction history and analytics.
- Support for bidders increasing their existing maximum bid.
- Distributed locking for concurrent bidding across multiple application instances.

## 🧠 Concepts Demonstrated

- Object-Oriented Programming
- Low-Level Design (LLD)
- SOLID Principles
- Design Patterns
- Proxy Bidding Algorithm
- Multithreading and Synchronization
- Exception Handling
- Spring Boot Architecture
- Hibernate and JPA
- Relational Database Design

---

**Built with Java and Spring Boot.**

*Designed to explore real-world auction mechanics, object-oriented design, and backend engineering principles.*
