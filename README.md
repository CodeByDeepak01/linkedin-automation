# LinkedIn Automation Platform

A Java Spring Boot-based job post and recruiter management platform designed to streamline job opportunity filtering, recruiter information extraction, and email outreach preparation.

The platform provides secure authentication, role-based access control, REST APIs, scheduled job processing, email draft management, and activity tracking through a React dashboard.

## Overview

Finding relevant job opportunities and contacting recruiters involves repetitive manual work. This project aims to simplify that workflow by organizing job post data, identifying relevant opportunities, extracting recruiter details from available post content, and preparing personalized email drafts.

## Key Features

### Authentication & Security
- User registration and login
- JWT-based authentication
- Spring Security integration
- Role-based access control (USER and ADMIN)
- Password encryption using BCrypt
- Protected API endpoints

### Job Post Management
- Create and manage job posts
- Filter relevant job opportunities using keywords
- Identify qualified posts based on location and posting date
- Track post processing status
- PostgreSQL database integration

### Recruiter Management
- Extract recruiter names and company details from available post content
- Extract email addresses using regular expressions
- Prevent duplicate recruiter records using email matching
- Manage recruiter information

### Email Management
- Generate email drafts for recruiters
- Create drafts using reusable email templates
- Review and approve email drafts
- Send approved emails through SMTP integration
- Maintain email history and sending status
- Test mode for safer email workflow development

### Scheduled Processing
- Spring Boot scheduling support
- Configurable recurring processing
- Planned six-hour processing interval
- Automated processing of saved, qualified job posts

### Dashboard
- React-based frontend
- Login and registration pages
- Protected dashboard
- Job post, recruiter, email draft, email history and template views
- Refresh and logout functionality

## Technology Stack

| Category | Technologies |
|---|---|
| Backend | Java, Spring Boot |
| Security | Spring Security, JWT, BCrypt |
| Database | PostgreSQL |
| ORM | Spring Data JPA, Hibernate |
| Frontend | React.js, JavaScript, CSS |
| Build Tool | Maven |
| API Testing | Postman, Swagger UI |
| Version Control | Git, GitHub |
| Email | JavaMailSender, SMTP |

## Project Architecture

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
├── frontend/
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── services/
│   │   └── App.jsx
│   └── package.json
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

**Note:** Job post collection from LinkedIn is not currently implemented. The platform processes posts supplied through its existing APIs or other authorized data sources.

## Getting Started

### Prerequisites

Install the following:

- Java 17 or compatible configured project JDK
- Maven
- PostgreSQL
- Node.js and npm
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

Configure your environment variables before starting the backend.

```properties
POSTGRES_DB_USERNAME=your_database_username
POSTGRES_DB_PASSWORD=your_database_password
JWT_SECRET=your_secure_jwt_secret
MAIL_USERNAME=your_email_address
MAIL_PASSWORD=your_email_app_password
```

Keep credentials and secrets out of GitHub. Use a local environment configuration and never commit real passwords, tokens, or application secrets.

### 4. Run the Backend

```bash
mvn spring-boot:run
```

Backend default address:

```text
http://localhost:8080
```

### 5. Run the Frontend

Open another terminal:

```bash
cd frontend
npm install
npm run dev
```

Frontend default address:

```text
http://localhost:5173
```

## API Documentation

The backend provides REST APIs for authentication, job posts, recruiters, email drafts, email templates, and email history.

If Swagger UI is configured, access it at:

```text
http://localhost:8080/swagger-ui/index.html
```

## Security

- JWT-based authentication
- BCrypt password hashing
- Role-based authorization
- Protected backend endpoints
- Environment-based configuration for sensitive credentials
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
| React Dashboard | Initial implementation |
| Six-hour Scheduled Processing | In development |
| End-to-End Automation | In development |
| Authorized External Job Data Integration | Planned |

## Future Enhancements

- Integration with authorized job data providers
- Complete end-to-end scheduled automation
- Advanced job matching and filtering
- Automated email draft generation
- Improved dashboard analytics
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

*Built with Java, Spring Boot, PostgreSQL and React.*
