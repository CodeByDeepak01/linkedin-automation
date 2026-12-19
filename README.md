# LinkedIn Automation Platform

A Java Spring Boot-based backend application designed to streamline job opportunity filtering, recruiter information extraction, and email outreach preparation through secure REST APIs and scheduled processing.

## Overview

Finding relevant job opportunities and contacting recruiters involves repetitive manual work. This project aims to simplify that workflow by organizing job post data, identifying relevant opportunities, extracting recruiter details from available post content, and preparing personalized email drafts.

## Key Features

### Authentication & Security
- User registration and login
- JWT-based authentication
- Spring Security integration
- Role-based access control (USER and ADMIN)
- Password encryption using BCrypt
- Protected REST API endpoints

### Job Post Management
- Create, retrieve and manage job posts
- Keyword-based job filtering
- Qualification based on location and posting date
- Processing status management
- PostgreSQL database integration

### Recruiter Management
- Extract recruiter names and company details from post content
- Extract email addresses using regular expressions
- Prevent duplicate recruiter records
- Manage recruiter information

### Email Management
- Generate email drafts for recruiters
- Reusable email templates
- Draft approval workflow
- SMTP integration
- Email history and status tracking
- Test mode for safer email development

### Scheduled Processing
- Spring Boot scheduling support
- Configurable recurring processing
- Planned six-hour processing interval
- Automated processing of saved, qualified job posts

### Database & Performance
- PostgreSQL integration
- Spring Data JPA and Hibernate
- Database indexing
- Pagination and filtering
- Centralized exception handling
- Request validation and DTO-based API responses

## Technology Stack

| Category | Technologies |
|---|---|
| Language | Java |
| Backend Framework | Spring Boot |
| Security | Spring Security, JWT, BCrypt |
| Database | PostgreSQL |
| ORM | Spring Data JPA, Hibernate |
| API Architecture | REST APIs |
| Email Integration | JavaMailSender, SMTP |
| Build Tool | Maven |
| API Testing | Postman, Swagger UI |
| Version Control | Git, GitHub |

## Backend Architecture

```text
linkedin-automation/
│
├── src/
│   └── main/
│       ├── java/com/deepcode/linkedinautomation/
│       │   ├── config/
│       │   ├── controller/
│       │   ├── dto/
│       │   ├── entity/
│       │   ├── exception/
│       │   ├── mapper/
│       │   ├── repository/
│       │   ├── security/
│       │   └── service/
│       │
│       └── resources/
│           └── application.properties
│
├── pom.xml
└── README.md
```

## Application Workflow

```text
Job Post Data
      |
      v
Job Post Management
      |
      v
Relevant Job Filtering
      |
      v
Qualified Job Filtering
      |
      v
Recruiter Information Extraction
      |
      v
Email Draft Generation
      |
      v
Admin Approval
      |
      v
Email Sending
      |
      v
Email History & Tracking
```

**Note:** Job post collection from LinkedIn is not currently implemented. The application processes posts supplied through its APIs or other authorized data sources.

## Getting Started

### Prerequisites

- Java 17 or compatible configured project JDK
- Maven
- PostgreSQL
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/CodeByDeepak01/linkedin-automation.git

cd linkedin-automation
```

### 2. Configure PostgreSQL

Create a database:

```sql
CREATE DATABASE linkedin_automation;
```

### 3. Configure Environment Variables

Configure these environment variables before starting the application:

```properties
POSTGRES_DB_USERNAME=your_database_username
POSTGRES_DB_PASSWORD=your_database_password
JWT_SECRET=your_secure_jwt_secret
MAIL_USERNAME=your_email_address
MAIL_PASSWORD=your_email_app_password
```

Never commit real credentials, passwords, tokens or application secrets to GitHub.

### 4. Run the Application

```bash
mvn spring-boot:run
```

Backend default address:

```text
http://localhost:8080
```

### 5. API Documentation

If Swagger UI is configured, access:

```text
http://localhost:8080/swagger-ui/index.html
```

## Security

- JWT-based authentication
- BCrypt password hashing
- Role-based authorization
- Protected REST API endpoints
- Environment-based sensitive configuration
- Email approval workflow

## Current Development Status

| Module | Status |
|---|---|
| Authentication & Authorization | Implemented |
| Job Post CRUD & Filtering | Implemented |
| Recruiter Extraction | Implemented |
| Email Draft Management | Implemented |
| Email Templates | Implemented |
| SMTP Integration & Test Mode | Implemented |
| Email History & Pagination | Implemented |
| Database Indexing | Implemented |
| Six-hour Scheduled Processing | In development |
| End-to-End Automation | In development |
| Authorized External Job Data Integration | Planned |

## Future Enhancements

- Integration with authorized job data providers
- Complete end-to-end scheduled automation
- Advanced job matching and filtering
- Automated email draft generation
- Execution logs and automation monitoring
- Improved error handling and retry mechanisms

## Disclaimer

This project is intended for educational and productivity purposes. It does not currently implement LinkedIn scraping or automated LinkedIn account access. External job data should be obtained through authorized sources and used in accordance with their terms and applicable privacy requirements.

Email outreach should be reviewed and approved before sending.

## Author

**Deepak**

B.Tech Computer Science & Engineering

IMS Engineering College, Ghaziabad

- GitHub: [@CodeByDeepak01](https://github.com/CodeByDeepak01)

---

*Built with Java, Spring Boot and PostgreSQL.*
