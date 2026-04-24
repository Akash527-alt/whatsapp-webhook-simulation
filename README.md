# WhatsApp Chatbot Backend Simulation

## Description
This project is a simple chatbot backend built using Spring Boot.
It simulates a WhatsApp webhook by receiving messages and sending predefined responses.

## Features
- REST API endpoint (/webhook)
- Accepts JSON input
- Returns predefined replies (Hi → Hello, Bye → Goodbye)
- Logs all incoming messages

## How to Run
1. Clone the repository
2. Run the Spring Boot application
3. Use Postman to test:
   POST http://localhost:8080/webhook

## Example Request
{\
"user": "Akash",\
"message": "Hi"\
}

## Example Response
{\
"reply": "Hello 👋",\
"timestamp": "2026-04-24T12:00:00"\
}