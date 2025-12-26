# 🌱 EcoQuest

**EcoQuest** is a gamified backend platform designed to encourage community service and eco-friendly activities. It allows users to join quests, track their progress, and earn rewards, demonstrating advanced Object-Oriented Programming (OOP) principles and Design Patterns in a real-world Spring Boot application.

## 🚀 Technologies Used
- **Language**: Java 17
- **Framework**: Spring Boot 3.2
- **Database**: H2 (In-Memory)
- **Persistence**: Spring Data JPA
- **Tools**: Maven, Lombok

## ✨ Key Features
- **User Management**: Create profiles and track gamified stats.
- **Quest System**: Sophisticated lifecycle management for community events.
- **Gamification**:
  - **Points System**: Dynamic scoring based on difficulty and impact.
  - **Badges**: Automated badge awarding (e.g., "Earth Guardian").
- **Real-time Simulation**: Console-based notifications for system events.

## 🧠 Design Patterns Implemented
This project strictly follows OOP principles and integrates the following patterns:

| Pattern | Usage |
|---------|-------|
| 🔄 **State** | Manages `Participation` lifecycle (`JOINED` → `IN_PROGRESS` → `COMPLETED` → `VERIFIED`). |
| ♟️ **Strategy** | Flexibly calculates points (e.g., `DifficultyBasedScoring`). |
| 🏭 **Factory** | Encapsulates logic for creating user `Badges` based on points. |
| 👀 **Observer** | Decouples notification logic from core services (`QuestObserver`). |

## 🛠️ How to Run
1. **Clone/Download** the repository.
2. **Run** with Maven:
   ```bash
   mvn spring-boot:run
   ```
3. **Verify** using the provided script (Windows):
   ```powershell
   ./verify_api.ps1
   ```
