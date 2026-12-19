# LinkedIn Automation – Recruiter Outreach Backend

A Java Spring Boot REST API that streamlines job opportunity filtering, recruiter information extraction, and email outreach preparation.

The application processes job-related posts, identifies relevant US opportunities from the last 24 hours, extracts recruiter details, and manages personalized email drafts with a mandatory human approval workflow before sending.

> **Important:** This application does not log in to LinkedIn or scrape LinkedIn pages. Job posts are submitted through the REST API (`POST /api/posts`). This allows authorized external job data providers to be integrated in the future.
>
> **Email safety:** SMTP test mode is enabled by default. Test emails are redirected to a configured test inbox to prevent accidental contact with real recruiters during development.

---

## Features

### Authentication & Security
- User registration and login
- JWT-based authentication
- Spring Security integration
- Stateless authentication
- BCrypt password hashing
- Role-based access control (`USER` and `ADMIN`)
- Protected REST API endpoints

### Job Post Management
- Create and retrieve job posts through REST APIs
- Keyword-based job filtering
- Filter posts published within the last 24 hours
- US-location-based qualification
- Post processing status management
- Request validation using Bean Validation

### Recruiter Extraction
- Extract recruiter names from post content
- Extract company information
- Extract email addresses using regular expressions
- Prevent duplicate recruiter records using email matching
- Associate recruiters with their original job posts

### Email Management
- Create reusable email templates
- Support dynamic template placeholders:
  - `{{recruiterName}}`
  - `{{companyName}}`
  - `{{recipientEmail}}`
- Generate personalized email drafts
- Human approval before sending
- SMTP integration using Gmail
- Test mode to prevent accidental real emails
- Email history and status tracking

### Scheduled Processing
- Background processing using Spring Boot Scheduling
- Automatic processing of saved, qualified job posts
- Configured six-hour execution interval
- Recruiter extraction during scheduled processing
- Execution logging and error handling

### Email History & Monitoring
- Track email sending status
- Filter history by status
- Search history by recipient
- Filter by date range
- Pagination support
- Centralized error handling

### Database & Performance
- PostgreSQL database integration
- Spring Data JPA and Hibernate
- Database indexing
- DTO-based request and response handling
- Entity-to-DTO mapping
- Global exception handling
- Consistent API response structure

---

## Technology Stack

| Category | Technologies |
|---|---|
| Language | Java 21 |
| Backend Framework | Spring Boot |
| API Architecture | REST APIs |
| Security | Spring Security, JWT |
| Password Hashing | BCrypt |
| Database | PostgreSQL |
| ORM | Spring Data JPA, Hibernate |
| Email Integration | Spring Mail, Gmail SMTP |
| Validation | Jakarta Bean Validation |
| API Documentation | Swagger / OpenAPI |
| Build Tool | Maven |
| Testing | JUnit 5, Mockito |
| Version Control | Git, GitHub |

---

## Application Workflow

```text
       Job Post Submission
          (REST API)
              |
              v
       PostgreSQL Database
              |
              v
      Scheduled Processing
         (Every 6 Hours)
              |
              v
       Relevant Post Filtering
              |
              v
       Qualified Post Filtering
       (Keyword + Last 24h + US)
              |
              v
      Recruiter Information
           Extraction
              |
              v
       Recruiter Management
              |
              v
       Email Draft Generation
         (Template Based)
              |
              v
        Human Approval
              |
              v
          Email Sending
              |
              v
       Email History & Tracking
```

**Workflow note:** Scheduled processing currently handles qualification and recruiter extraction for saved posts. Email draft creation, approval, and sending are available through separate APIs; automatic draft generation is a planned workflow enhancement.

### Processing Statuses

**Post Processing**

```text
PENDING
   |
   v
PROCESSING
   |
   +------> PROCESSED
   |
   +------> FAILED
```

**Email Draft Processing**

```text
PENDING
   |
   v
APPROVED
   |
   v
SENDING
   |
   +------> SENT
   |
   +------> TEST_SENT
   |
   +------> FAILED
```

---

## Project Structure

```text
src/main/java/com/deepcode/linkedinautomation/
│
├── config/
│   └── Application and security configuration
│
├── controller/
│   └── REST API controllers
│
├── dto/
│   └── Request and response DTOs
│
├── entity/
│   └── JPA entities
│
├── exception/
│   └── Global exception handling
│
├── mapper/
│   └── Entity and DTO mapping
│
├── repository/
│   └── Spring Data JPA repositories
│
├── security/
│   └── JWT authentication and security filters
│
├── service/
│   └── Business logic and processing services
│
├── scheduler/
│   └── Scheduled background processing
│
└── util/
    └── Pagination and utility classes

src/main/resources/
└── application.properties

pom.xml
README.md
```

---

## Getting Started

### Prerequisites

Make sure you have installed:

- Java 21
- Maven
- PostgreSQL
- Git
- Gmail account with an App Password for SMTP testing

### 1. Clone the Repository

```bash
git clone https://github.com/CodeByDeepak01/linkedin-automation.git

cd linkedin-automation
```

Replace `REPOSITORY-NAME` with your actual GitHub repository name.

### 2. Create the PostgreSQL Database

Open PostgreSQL or pgAdmin and execute:

```sql
CREATE DATABASE linkedin_automation;
```

### 3. Configure Environment Variables

Configure the following environment variables before starting the application.

| Variable | Description |
|---|---|
| `POSTGRES_DB_USERNAME` | PostgreSQL username |
| `POSTGRES_DB_PASSWORD` | PostgreSQL password |
| `JWT_SECRET` | Secure JWT signing secret |
| `MAIL_USERNAME` | Gmail sender address |
| `MAIL_APP_PASSWORD` | Gmail App Password |
| `MAIL_TEST_RECIPIENT` | Email address used for test delivery |
| `MAIL_TEST_MODE` | `true` for test mode |
| `SPRING_PROFILES_ACTIVE` | Active Spring profile |

For production configuration, use the database environment variable names expected by your production profile, such as `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD`.

**Security:** Never commit real passwords, JWT secrets, SMTP credentials, or environment files containing secrets to GitHub. Always match environment variable names with your actual `application.properties` configuration.

### 4. Run the Backend

Using Maven Wrapper:

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Or using installed Maven:

```bash
mvn spring-boot:run
```

The backend runs at:

```text
http://localhost:8080
```

### 5. Access Swagger UI

If Swagger UI is enabled:

```text
http://localhost:8080/swagger-ui/index.html
```

Use Swagger UI to explore endpoints, submit requests, and test API responses.

### 6. Run Tests

```bash
./mvnw test
```

On Windows:

```powershell
.\mvnw.cmd test
```

---

## API Overview

All protected endpoints require:

```http
Authorization: Bearer <JWT_TOKEN>
```

| Module | Method | Endpoint |
|---|---|---|
| Register | POST | `/api/auth/register` |
| Login | POST | `/api/auth/login` |
| Create Post | POST | `/api/posts` |
| Get Posts | GET | `/api/posts` |
| Relevant Posts | GET | `/api/posts/relevant` |
| Qualified Posts | GET | `/api/posts/qualified` |
| Extract Recruiter | POST | `/api/recruiters/extract/{postId}` |
| Get Recruiters | GET | `/api/recruiters` |
| Create Template | POST | `/api/email-templates` |
| Get Templates | GET | `/api/email-templates` |
| Get Template | GET | `/api/email-templates/{id}` |
| Update Template | PUT | `/api/email-templates/{id}` |
| Create Draft | POST | `/api/email-drafts/create/{recruiterId}` |
| Create Draft with Template | POST | `/api/email-drafts/create/{recruiterId}/template/{templateId}` |
| Get Drafts | GET | `/api/email-drafts` |
| Get Draft | GET | `/api/email-drafts/{draftId}` |
| Approve Draft | PUT | `/api/email-drafts/approve/{draftId}` |
| Send Draft | POST | `/api/email-drafts/send/{draftId}` |
| Email Test | POST | `/api/email/test` |
| Email History | GET | `/api/email-history` |
| Admin Dashboard | GET | `/api/admin/dashboard` |

Additional email history endpoints support status filtering, recipient filtering, date-range filtering, and pagination.

For complete request and response schemas, refer to Swagger UI.

---

## Design Decisions

**1. JWT Authentication**

Uses token-based authentication to secure backend APIs without maintaining server-side login sessions.

**2. Human Approval Workflow**

Email drafts must be reviewed and approved before sending. This prevents accidental or unintended outreach.

**3. Email Test Mode**

Test mode helps validate email functionality without contacting real recruiters during development.

**4. Recruiter Deduplication**

Email-based matching prevents duplicate recruiter records from being stored.

**5. DTO-Based Architecture**

Request and response DTOs separate API contracts from database entities.

**6. Centralized Exception Handling**

A global exception handler provides consistent error responses across the application.

**7. Database Indexing**

Indexes improve query performance for frequently accessed database fields.

---

## Current Development Status

| Module | Status |
|---|---|
| JWT Authentication | Implemented |
| User Registration & Login | Implemented |
| Role-Based Authorization | Implemented |
| Job Post Management | Implemented |
| Keyword-Based Filtering | Implemented |
| Last 24-Hour Filtering | Implemented |
| US Location Filtering | Implemented |
| Recruiter Extraction | Implemented |
| Recruiter Deduplication | Implemented |
| Email Template Management | Implemented |
| Email Draft Management | Implemented |
| Human Draft Approval | Implemented |
| SMTP Integration | Implemented |
| Email Test Mode | Implemented |
| Email History & Pagination | Implemented |
| Database Indexing | Implemented |
| Scheduled Post Processing | Implemented / configured for 6 hours |
| Automatic External Job Collection | Planned |
| End-to-End Automatic Draft Generation | Planned |

---

## Known Limitations & Future Enhancements

- Integrate an authorized external job data provider for automatic post collection.
- Move job qualification filtering from Java streams into optimized database queries.
- Improve US location validation using standardized state codes and whole-word matching.
- Implement recruiter-level outreach cooldowns to avoid repeated emails.
- Restrict sensitive email approval and sending operations to ADMIN users.
- Automate email draft generation after recruiter extraction.
- Improve scheduler retry and recovery mechanisms.
- Add integration testing using Testcontainers.
- Add rate limiting and unsubscribe management for responsible outreach.
- Add automation monitoring and execution history.

---

## Responsible Use

This project is designed for educational and productivity purposes.

- It does not automate LinkedIn login or scraping.
- Use authorized sources for external job data.
- Respect applicable privacy requirements and anti-spam regulations.
- Review recipient information before contacting recruiters.
- Keep email test mode enabled during development.
- Require appropriate authorization and consent before live outreach.

---

## Author

**Deepak**

B.Tech Computer Science & Engineering  
IMS Engineering College, Ghaziabad

GitHub: [@CodeByDeepak01](https://github.com/CodeByDeepak01)

---

**Built with Java, Spring Boot, Spring Security and PostgreSQL.**
