<div align="center">

# 📋 Task Management System

**A robust RESTful API for task management built with Java, Spring Boot, and JWT Authentication.**

[![Java](https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge&logo=java)](https://www.java.com/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-green?style=for-the-badge&logo=spring-boot)](https://spring.io/projects/spring-boot)
[![Spring Security](https://img.shields.io/badge/Spring_Security-JWT-blue?style=for-the-badge&logo=spring-security)](https://spring.io/projects/spring-security)
[![SQLite](https://img.shields.io/badge/SQLite-Database-lightgrey?style=for-the-badge&logo=sqlite)](https://www.sqlite.org/)
[![Maven](https://img.shields.io/badge/Maven-Build-red?style=for-the-badge&logo=apache-maven)](https://maven.apache.org/)

</div>

---

## 📖 About the Project
This project is a backend application designed to help users organize their daily tasks. It features a complete authentication system where users can register, log in, and securely manage their own to-do lists. 

**Key Features:**
*   **User Authentication:** Secure registration and login using JSON Web Tokens (JWT).
*   **Data Isolation:** Each user can only see and manage their own tasks.
*   **Full CRUD:** Create, read, update (toggle completion), and delete tasks.
*   **Database:** Lightweight SQLite database integrated via Hibernate/JPA.
*   **Validation & Exception Handling:** Robust error handling and data validation.

## 🛠️ Tech Stack
*   **Language:** Java 17+
*   **Framework:** Spring Boot 3.x
*   **Security:** Spring Security, JWT (jjwt)
*   **Database:** SQLite, Spring Data JPA, Hibernate
*   **Tools:** Maven, Lombok, Postman

## 🚀 Getting Started

### Prerequisites
*   Java Development Kit (JDK) 17 or higher.
*   Maven (or use the included Maven Wrapper).
*   IDE (Visual Studio Code, IntelliJ IDEA, etc.).

### Installation & Run
1. **Clone the repository:**
   ```bash
   git clone https://github.com/Bloodmoon001/Task-Manager.git
   cd Task-Manager

2. **Run the application:**
   Using the Maven wrapper:
   ```bash
   # Windows
   mvnw.cmd spring-boot:run
   
   # macOS/Linux
   ./mvnw spring-boot:run

   ## 📡 API Endpoints

### 🔐 Authentication (`/api/auth`)
| Method | Endpoint | Description | Requires Token |
| :--- | :--- | :--- | :--- |
| `POST` | `/register` | Register a new user | ❌ No |
| `POST` | `/login` | Login and receive a JWT | ❌ No |

### 📝 Tasks (`/api/tasks`)
*Note: All task endpoints require a valid JWT in the `Authorization` header (`Bearer <token>`).*

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/` | Get all tasks for the current user |
| `POST` | `/` | Create a new task |
| `PATCH` | `/{id}/toggle` | Toggle task completion status |
| `DELETE` | `/{id}` | Delete a task by ID |

## 📂 Project Structure
```text
src/main/java/com/example/taskmanager/
├── config/          # Configuration classes (Security)
├── controller/      # REST API endpoints (AuthController, TaskController)
├── dto/             # Data Transfer Objects (Requests & Responses)
├── exception/       # Custom exceptions and global handlers
├── model/           # JPA Entities (User, Task)
├── repository/      # Spring Data JPA Interfaces
├── security/        # JWT Utilities, Filters, and Custom UserDetailsService
└── service/         # Business logic (AuthService, TaskService)
```

<div align="center">

### 📋 Система управления задачами (Task Manager)
**Надежный RESTful API для управления задачами, созданный на Java, Spring Boot с использованием JWT-аутентификации.**

</div>

## 📖 О проекте
Этот проект представляет собой бэкенд-приложение, помогающее пользователям организовывать свои повседневные задачи. В приложении реализована полноценная система безопасности: пользователи могут регистрироваться, входить в систему и безопасно управлять своими личными списками дел.

**Ключевые особенности:**
*   **Аутентификация:** Безопасная регистрация и вход с использованием JSON Web Tokens (JWT).
*   **Изоляция данных:** Каждый пользователь видит и управляет только *своими* задачами.
*   **Полный CRUD:** Создание, чтение, обновление статуса и удаление задач.
*   **База данных:** Легковесная база SQLite, интегрированная через Hibernate/JPA.
*   **Валидация и обработка ошибок:** Надежная обработка исключений и проверка входящих данных.

## 🛠️ Стек технологий
*   **Язык:** Java 17+
*   **Фреймворк:** Spring Boot 3.x
*   **Безопасность:** Spring Security, JWT (библиотека jjwt)
*   **База данных:** SQLite, Spring Data JPA, Hibernate
*   **Инструменты:** Maven, Lombok, Postman

## 🚀 Как запустить

### Требования
*   Java Development Kit (JDK) 17 или выше.
*   Maven (или встроенная обертка Maven Wrapper).
*   Любая IDE (Visual Studio Code, IntelliJ IDEA и т.д.).

### Установка и запуск
1. **Склонируйте репозиторий:**
   ```bash
   git clone https://github.com/Bloodmoon001/Task-Manager.git
   cd Task-Manager
2. **Запустите приложение:**
Используя Maven Wrapper:

```bash
# Windows
mvnw.cmd spring-boot:run

# macOS/Linux
./mvnw spring-boot:run
```
*(Приложение запустится на http://localhost:8080. Файл базы данных (task_manager.db) создастся автоматически в корневой папке.)*

## 📡 Эндпоинты API

### 🔐 Аутентификация (`/api/auth`)
| Метод | Эндпоинт | Описание | Нужен токен |
| :--- | :--- | :--- | :--- |
| `POST` | `/register` | Регистрация нового пользователя | ❌ Нет |
| `POST` | `/login` | Вход и получение JWT-токена | ❌ Нет |

### 📝 Задачи (`/api/tasks`)
*Внимание: Все эндпоинты для работы с задачами требуют наличия валидного JWT в заголовке `Authorization` (`Bearer <токен>`).*

| Метод | Эндпоинт | Описание |
| :--- | :--- | :--- |
| `GET` | `/` | Получить все задачи текущего пользователя |
| `POST` | `/` | Создать новую задачу |
| `PATCH` | `/{id}/toggle` | Переключить статус выполнения задачи |
| `DELETE` | `/{id}` | Удалить задачу по ID |

## 📂 Структура проекта
*(Структура пакетов подробно описана в английской версии выше)*
---
*Built with ❤️ using Java and Spring Boot.*