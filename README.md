# PROCTOR HUB 

## Overview
Proctor Hub is an exam booking web application designed for students, professors, and disability counsellors. It aims to facilitate the process of scheduling, managing, and taking exams with necessary accommodations.

## Features Implemented

**User Authentication & Registration**
- **PR0001 - User registers with credentials and ID number**: Users can sign up for an account using their institutional ID.
- **PR0002 - System validates ID**: The system ensures the provided ID is valid against institutional records.
- **PR0003 - System assigns role based on ID**: Users are automatically assigned appropriate roles (Student, Professor, Disability Counsellor, Admin).
- **PR0004 - System sends email verification code**: A verification code is generated to verify their account. (Note: The project currently mocks sending emails by printing them to the logs via SLF4J).
- **PR0005 - User verifies email**: Users confirm their identity by entering the verification code.
- **PR0006 - System activates account**: Once verified, the account becomes fully active.

**Login and Access Control**
- **PR0007 - User enters credentials**: Secure login functionality.
- **PR0008 - System authenticates User**: Verifies email and password.
- **PR0009 - System grants role-based access**: Displays specific dashboards (e.g., Student dashboard vs. Professor dashboard) depending on the user's role.

**Password Recovery**
- **PR0010 - User requests password reset**
- **PR0011 - System emails reset code**: (Note: The project currently mocks sending emails by printing them to the logs via SLF4J).
- **PR0012 - User submits new password**
- **PR0013 - System updates password**

## Getting Started Instructions

### Prerequisites
- Java 8 EE
- Maven 3.x
- MySQL 8 (Community Version)
- Tomcat 9

### Installation
1. **Clone the repository**
   ```bash
   git clone https://github.com/mirandamurphy/proctor-hub.git
   cd proctor-hub
   ```

2. **Database Setup**
   - Create a MySQL database and import the provided schema.
   ```bash
   mysql -u root -p < proctorhub.sql
   ```

3. **Build the Application**
   Use Maven to resolve dependencies and build the WAR file:
   ```bash
   mvn clean install
   ```

4. **Run the Application**
   Deploy the generated `target/proctorhub.war` to your Tomcat or compatible Servlet container server.

## Technologies Used
- **Java 8 EE**: Core programming language and enterprise edition platform.
- **MySQL 8 (Community Version)**: Relational database.
- **HikariCP 4.0.3**: Database connection pool.
- **jBCrypt**: Password hashing library.
- **Tomcat 9**: Servlet container (compatible with the generated WAR file).

## Limitations & Scope
User authentication and authorization were the **sole focus** for this project. Consequently, the following core exam management features are considered out of scope and are **not yet implemented**:
- **Exam Booking**: Students cannot yet book or schedule their exams.
- **Course Management**: Professors cannot create or manage courses.
- **Exam Management**: Professors cannot upload or define exam details (duration, format).
- **Accommodations Workflow**: Disability counsellors cannot yet review, approve, or manage specific accommodations for student exams.

## What I Learned
- Gained a behind-the-scenes understanding of how Servlet technology works.
- Implemented user authentication from scratch without relying on abstractions like ORMs, Spring Security, or ExceptionHandlers. This provided a much deeper appreciation for what happens under the hood when using frameworks like Spring/Spring Boot.
- Learned how to resourcefully search for and integrate libraries compatible with older technologies, such as jBCrypt for password hashing and HikariCP for database connection pooling.
- Explored integrating design patterns into systems and observed their benefits, such as using the Singleton pattern for the MySQL database connection manager.
- Reinforced the importance of testing in software development.

## Database Schema (ERD)

```mermaid
erDiagram
    ROLE ||--o{ USER_ROLE : "referenced by"
    ROLE ||--o{ USER : "assigned to"
    USER_ROLE ||--o{ USER : "identifies"

    ROLE {
        int role_id PK
        varchar role_name
    }
    USER_ROLE {
        varchar institution_id PK
        int role_id FK
    }
    COURSE {
        int course_id PK
        varchar course_code
        varchar course_name
    }
    EXAM {
        int exam_id PK
        varchar title
        varchar exam_format
        smallint duration
        datetime due_date
    }
    USER {
        int user_id PK
        varchar email
        varchar password_hash
        tinyint verified_status
        int role_id FK
        varchar institution_id FK
        varchar first_name
        varchar last_name
        timestamp created_at
    }
```
