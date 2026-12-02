# QUIZZO – Interactive Quiz Management System

A full-stack web application that provides an interactive platform for creating, managing, and participating in online quizzes. QUIZZO offers separate experiences for Students and Faculty, with automated evaluation and result management.

## 🚀 Features

### 👨‍🎓 Student
- Register and log in securely.
- View available quizzes.
- Participate in quizzes.
- Submit answers and receive automatically evaluated results.
- View quiz scores and results.

### 👨‍🏫 Faculty
- Log in through the Faculty role.
- Create and manage quizzes.
- Add questions and answer options.
- Manage quiz content.
- View student submissions and results.

### ⚙️ General
- Role-based access for Students and Faculty.
- REST API integration.
- JWT-based authentication.
- Automated answer evaluation.
- Case-insensitive answer comparison.
- Database integration for storing users, quizzes, questions, and results.

## 🛠️ Tech Stack

| Layer | Technologies |
|---|---|
| Frontend | React.js, JavaScript, HTML, CSS |
| Backend | Java, Spring Boot |
| Database | MySQL |
| API | REST APIs |
| Authentication | JWT |
| Build Tool | Maven |
| Version Control | Git, GitHub |

## 🏗️ Project Architecture

```text
QUIZZO/
│
├── frontend/
│   ├── src/
│   ├── public/
│   └── package.json
│
├── backend/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       └── resources/
│   └── pom.xml
│
└── README.md
```

*Note: Adjust the folder names above if your actual project structure is different.*

## ⚙️ Getting Started

### Prerequisites

Make sure you have installed:

- Java JDK
- Node.js and npm
- MySQL
- Maven

### 1. Clone the Repository

```bash
git clone https://github.com/Varsha-bp/Quiz-Management-System.git
cd Quiz-Management-System
```

### 2. Configure the Database

Create a MySQL database for the application.

```sql
CREATE DATABASE quizzo;
```

Configure your database URL, username, and password in the backend's `application.properties` file.

### 3. Run the Backend

Navigate to the backend directory:

```bash
cd backend
```

Run the Spring Boot application:

```bash
mvn spring-boot:run
```

Backend runs on:

`http://localhost:8080`

### 4. Run the Frontend

Open another terminal and navigate to the frontend directory:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Start the React application:

```bash
npm start
```

Frontend runs on:

`http://localhost:8081`

*Use the actual frontend command and port configured in your project if they differ.*

## 🎯 Project Objective

The main objective of QUIZZO is to simplify online assessment by providing a centralized platform where faculty can conduct quizzes and students can participate and receive results efficiently.

⭐ If you find this project interesting, feel free to explore the repository!
