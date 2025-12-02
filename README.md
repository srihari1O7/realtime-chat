# Scalable Real-Time Chat Application

A high-performance chat backend built using **Java 17**, **Spring Boot**, **Redis**, and **MySQL**.  
Fully containerized and production-ready using **Docker** and **Docker Compose**.

---

## Architecture
* **Backend:** Spring Boot 3 with Spring WebSocket (STOMP protocol)
* **Database:** MySQL 8.0 (persistent message storage)
* **Cache / PubSub:** Redis (online user tracking + Pub/Sub messaging between instances)
* **Deployment:** Docker and Docker Compose

---

## Features
* Real-time messaging using WebSockets  
* Secure one-to-one private chat  
* Redis-powered online user tracking (presence system)  
* Message history stored and retrieved from MySQL  
* Redis Pub/Sub enables horizontal scaling across multiple server instances  

---

## How to Run

### 1. Prerequisite
Install **Docker Desktop**.

### 2. Start the System
```bash
docker-compose up --build
```

### 3. Access
- **Frontend:** http://localhost:8080  
- **API:** http://localhost:8080/api/users/online

---

## API Endpoints

### Get Online Users  
```
GET /api/users/online
```
Returns list of currently connected users (via Redis).

### Get Chat History  
```
GET /api/messages/{sender}/{recipient}
```
Fetch private message history between two users (from MySQL).

### Debug - Get All Messages  
```
GET /api/messages/all
```

---

## Next Steps (Optional Enhancements)
- Add typing indicators  
- Add message read receipts  
- Add group chat with Redis channels  
- Add message delivery acknowledgements  

