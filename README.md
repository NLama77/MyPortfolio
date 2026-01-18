# Systems & Data Engineering Portfolio
### Developed by Nabin Lama

A robust, full-stack portfolio system built with **Java Spring Boot 3** and **MySQL**. This project demonstrates a production-grade backend architecture, secure administration, and a data-aware philosophy.

---

## 🛠 Project Philosophy
> "Creating software systems that are practical, scalable, and data-aware."

This platform is designed to bridge the gap between high-performance distributed systems and clean user interfaces. As a Teaching Assistant at NKU, I prioritize **clean architecture**, **clear abstractions**, and **maintainable logic**.

## 🏗 Tech Stack & Architecture
- **Backend:** Java 21, Spring Boot 3.x, Spring Data JPA, Spring Security
- **Frontend:** Thymeleaf, Bootstrap 5, CSS3 (Custom Animations & Staggered Fade-ins)
- **Database:** MySQL 8.0
- **Build Tool:** Maven



## 🔐 Key Engineering Features
- **Secure Admin Console:** Integrated Spring Security with custom authentication flows for managing projects, skills, and experience.
- **Dynamic Content Management:** Fully database-driven sections using Thymeleaf `th:each` loops for real-time portfolio updates.
- **Multipart File Handling:** Secure upload system for project preview images, stored in a managed directory structure.
- **Scalability-First Design:** Built to highlight data-intensive projects (e.g., Apache Spark pipelines handling 460,000+ records).

## 📂 System Structure
```text
src/main/java/com/nabinlama/portfolio/
├── controller/    # Route handling & Security Logic
├── entity/        # Database Entities (Project, Skill, Experience)
├── repository/    # JPA Interfaces for MySQL persistence
└── service/       # Business Logic Layer
