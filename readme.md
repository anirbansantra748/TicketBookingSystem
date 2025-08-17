🎟️ Ticket Booking System (Java)

A modular, object-oriented ticket booking application written in Java.
The project simulates a real-world ticketing platform, with event management, user profiles, and booking services.

This repo is designed to demonstrate:

Clean project structure (separating models, services, and entry point)

OOP principles (encapsulation, abstraction, modularity)

Scalability for future improvements (seat selection, persistent storage, GUI)

🚀 Key Features

🎭 Event Management – Create and manage events (name, date, venue).

👤 User Profiles – Register and manage users.

🎟️ Booking System – Book tickets linked to events & users.

🔑 Unique Identifiers – Every event, user, and booking gets a UUID.

🧩 Separation of Concerns – Business logic handled by services, data by models.

📂 Project Structure
TicketBookingSystem/
│── src/
│   └── TicketBookingSystem/
│       ├── models/          # Core entities (Event, User, TicketBooking)
│       ├── services/        # Business logic (BookingService)
│       └── Main.java        # Application entry point
│
├── .gitignore
└── README.md


models/ → Encapsulates data (like Event, User, TicketBooking)

services/ → Core business rules (like creating bookings)

Main.java → Entry point to simulate the booking process

⚙️ Installation & Running

Clone the repo:

git clone https://github.com/<your-username>/TicketBookingSystem.git


Compile the project:

javac -d out src/TicketBookingSystem/**/*.java


Run the application:

java -cp out TicketBookingSystem.Main

📸 Example Run
🎟 Welcome to the Ticket Booking System 🎟

Available Events:
1. Music Concert (2025-09-12) at City Hall
2. Tech Conference (2025-10-05) at Convention Center

Choose an event: 1
Enter your name: Anirban

✅ Booking Successful!
Ticket ID: 3f2a9b12-8a11-4c92-95ab-bc8f8d2e6f13

🛠️ Tech Stack

Language: Java (17+)

Build Tool: javac (no external frameworks, lightweight & portable)

Core Concepts:

Object-Oriented Programming (OOP)

UUID for unique identifiers

Modular layered architecture

🧠 Learning Outcomes

Writing clean, modular Java code

Designing a layered architecture (Models → Services → Application)

Using UUIDs for unique object identification

Building a foundation that can be extended to:

Persistent storage (file system or DB)

Seat allocation

REST APIs with Spring Boot

GUI with JavaFX

🔮 Future Enhancements

Seat management system 🎭

File/Database persistence 💾

REST API for online ticketing 🌐

Graphical interface (JavaFX) 🖥️

Payment integration 💳

👨‍💻 Author

Anirban Santra

📧 [your.email@example.com]

🌐 GitHub | LinkedIn
