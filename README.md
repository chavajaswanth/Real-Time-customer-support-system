# Real-Time Customer Support System

A backend application built using **Java** and **Spring Boot** that enables real-time communication between customers and support agents. The system provides ticket management, persistent chat messages, and a simple automated chatbot to assist users with common queries before escalating to a human agent.

---

## Features

- Create and manage customer support tickets
- Assign tickets to support agents
- Close support tickets
- Store chat messages in a MySQL database
- Real-time messaging using WebSockets (STOMP + SockJS)
- Rule-based chatbot for handling common customer queries
- Handoff to a support agent when chatbot assistance is insufficient
- RESTful API architecture

---

## Tech Stack

- Java 17
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- Spring WebSocket (STOMP + SockJS)
- MySQL
- Maven
- Lombok

---

## Project Architecture


Client
   │
REST APIs / WebSocket
   │
Spring Boot Application
   │
Service Layer
   │
Spring Data JPA
   │
MySQL Database

---

## Project Structure


src/main/java
│
├── config
│   └── WebSocketConfig
│
├── controller
│   ├── UserController
│   ├── TicketController
│   ├── MessageController
│   └── ChatWebSocketController
│
├── model
│   ├── User
│   ├── Ticket
│   ├── Message
│   ├── UserRole
│   └── TicketStatus
│
├── repository
│   ├── UserRepository
│   ├── TicketRepository
│   └── MessageRepository
│
├── service
│   ├── UserService
│   ├── TicketService
│   ├── MessageService
│   └── BotService
│
└── ChatsystemApplication


---

## Chatbot

The project includes a simple rule-based chatbot capable of responding to common support requests such as:

- Login issues
- Payment-related queries
- Delivery status
- Request to connect with a support agent

If the chatbot cannot determine an appropriate response, it asks the customer whether they would like to speak with a human support agent.

---

## Database

The application uses **MySQL** to persist:

- Users
- Support Tickets
- Chat Messages

Spring Data JPA is used for database interaction.

---

## Getting Started

### Prerequisites

- Java 17+
- Maven
- MySQL


## Future Enhancements

- JWT Authentication
- Spring Security
- Role-based Authorization
- Email Notifications
- File Attachments
- Dashboard Analytics
- Docker Support
- AI-powered chatbot integration using an LLM
- Unit and Integration Tests

---

## Learning Outcomes

Through this project I gained practical experience in:

- Spring Boot application development
- REST API design
- WebSocket-based real-time communication
- Spring Data JPA
- MySQL integration
- Layered backend architecture
- Building a basic chatbot using rule-based logic

---

## Author

**Jaswanth Chava**

GitHub:
https://github.com/chavajaswanth
