# Banking-Project-Loan-MicroService

## 📌 Project Overview
Loan Microservice is a core component of an **Enterprise Banking Management Platform** developed using Spring Boot and Microservices Architecture.
It is responsible for managing the complete loan lifecycle, including loan applications, loan details management, loan approval, rejection, EMI calculations, and loan status tracking.
The service provides RESTful APIs for managing loan-related operations and uses MySQL for persistent data storage.
Apache Kafka is integrated to enable asynchronous, event-driven communication with other microservices, particularly Notification Service and Audit Service.
The application follows a layered architecture using Spring Boot, Spring Data JPA, Hibernate, MySQL, Apache Kafka, DTOs, validation, and centralized exception handling.

## 🚀 Features
- Apply for different types of loans.
- Retrieve loan details using Loan ID.
- Retrieve all loan applications.
- Retrieve loans based on Customer ID.
- Update existing loan information.
- Approve loan applications.
- Reject loan applications.
- Track loan application status.
- Support different loan types such as Personal, Home, Car, and Education Loans.
- Calculate monthly EMI.
- Manage loan repayment information (if implemented).
- Pagination and sorting support.
- Search and filter loan records.
- Request validation using Jakarta Validation.
- Centralized exception handling.
- Standardized API responses.
- Automatic creation and modification timestamps.
- Kafka-based asynchronous event publishing.
- Integration with Notification and Audit Services.

## 🛠️ Technologies Used
| Technology | Purpose |
|---|---|
| Java | Programming Language |
| Spring Boot | Backend Framework |
| Spring Data JPA | Database Operations |
| Hibernate | ORM Framework |
| MySQL | Relational Database |
| Apache Kafka | Event-Driven Communication |
| Spring Kafka | Kafka Integration |
| Maven | Build and Dependency Management |
| REST API | Service Communication |
| Jakarta Validation | Request Validation |
| Lombok | Boilerplate Code Reduction |
| Postman | API Testing |
| IntelliJ IDEA | Development Environment |
| Git & GitHub | Version Control |

## 🏗️ Project Architecture
The application follows a layered architecture with Kafka-based asynchronous communication.

             Loan Microservice
                     |
                     v
                 Controller
                     |
                     v
                   Service
                     |
                     v
                 ServiceImpl
                     |
                     v
                 Repository
                     |
                     v
                   MySQL

                     |
                     v
                Kafka Producer
                     |
                     v
                 Kafka Topic
                     |
              ----------------
              |              |
              v              v
       Notification       Audit
         Service          Service

## 📂 Package Structure

com.hasan
    |
    |-- controller
    |-- DTO
    |-- entity
    |-- repository
    |-- service
    |-- service.impl
    |-- exception
    |-- config
    |-- producer
    |-- consumer
    |-- LoanServiceApplication.java

*Note: Adjust the package structure according to your actual implementation.*

## 🗄️ Database Configuration
The application uses MySQL as its primary relational database for storing loan application and loan-related information.
Configure the following properties in `application.properties`:

spring.datasource.url=jdbc:mysql://localhost:3306/loan_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

**Note:** Replace the database name, username, and password according to your local configuration.

## 📨 Apache Kafka Integration
Apache Kafka is integrated to support asynchronous communication between Loan Service and other banking microservices.

### Kafka Event Flow

              Loan Service
                   |
                   v
              Loan Operation
                   |
                   v
              Kafka Producer
                   |
                   v
               Kafka Topic
                   |
             --------------
             |            |
             v            v
       Notification     Audit
         Service        Service
             |            |
             v            v
       Loan Status     Audit Log
       Notification    Recording

### Loan Events
Examples of loan-related events:
- LOAN_APPLIED
- LOAN_APPROVED
- LOAN_REJECTED
- LOAN_STATUS_UPDATED
- LOAN_CLOSED

*The actual events depend on the event types implemented in the application.*

## 💰 EMI Calculation
The service can calculate the monthly EMI based on the principal amount, annual interest rate, and loan tenure.
EMI Formula:
EMI = P × R × (1 + R)^N / ((1 + R)^N - 1)
Where:
- P = Principal Loan Amount
- R = Monthly Interest Rate
- N = Loan Tenure in Months

Example:
Loan Amount    : ₹5,00,000
Annual Interest: 10%
Loan Tenure    : 60 Months
Monthly EMI    : Approximately ₹10,624

## ⚙️ Prerequisites
Before running the application, ensure the following are installed:
- JDK 17 or above
- Maven
- MySQL Server
- Apache Kafka
- IntelliJ IDEA / Eclipse
- Postman (for API testing)

## ▶️ How to Run the Project
### Step 1: Clone the Repository
git clone YOUR_GITHUB_REPOSITORY_URL

### Step 2: Navigate to the Project Directory
cd Banking-Project-Loan-MicroService

### Step 3: Create the MySQL Database
CREATE DATABASE loan_db;

### Step 4: Configure Database Credentials
Update your database URL, username, and password in `application.properties`.

### Step 5: Configure Apache Kafka
Ensure your Kafka broker is running and configure the bootstrap server:
spring.kafka.bootstrap-servers=localhost:9092

### Step 6: Build the Application
mvn clean install

### Step 7: Run the Application
mvn spring-boot:run

The Loan Microservice will start on the configured application port.

## 🔗 API Functionalities
| HTTP Method | Functionality |
|---|---|
| POST | Apply for Loan |
| GET | Get Loan By ID |
| GET | Get All Loans |
| GET | Get Loans By Customer ID |
| PUT | Update Loan Details |
| PUT | Approve Loan |
| PUT | Reject Loan |
| GET | Calculate EMI |
| GET | Search Loans |
| GET | Pagination and Sorting |

*Note: Update the endpoint paths according to your actual controller mappings.*

## 🧪 API Testing
All REST APIs can be tested using Postman.
Test the following scenarios:
- Submitting a new loan application.
- Retrieving loan details using Loan ID.
- Retrieving loans based on Customer ID.
- Updating loan application information.
- Approving loan applications.
- Rejecting loan applications.
- Calculating monthly EMI.
- Validating loan application requests.
- Handling invalid loan details.
- Testing pagination and sorting.
- Verifying Kafka event publishing.
- Verifying notification and audit event consumption.

## ⚠️ Exception Handling
The application implements centralized exception handling to manage loan-related errors consistently.
Examples:
- LoanNotFoundException
- InvalidLoanApplicationException
- LoanApprovalException
- ResourceNotFoundException
- BusinessException
- MethodArgumentNotValidException
- GlobalExceptionHandler

## 🎯 Learning Outcomes
Through this project, I gained practical experience in:
- Developing banking microservices using Spring Boot.
- Implementing loan application management.
- Developing loan approval and rejection workflows.
- Integrating MySQL using Spring Data JPA and Hibernate.
- Implementing RESTful APIs.
- Working with DTOs and layered architecture.
- Implementing validation and centralized exception handling.
- Developing pagination, sorting, and search functionality.
- Implementing EMI calculations.
- Integrating Apache Kafka for asynchronous communication.
- Implementing event-driven communication between microservices.
- Understanding banking loan management workflows.
- Managing source code using Git and GitHub.

## 👨‍💻 Developer
**Mohd Hasan**
Java Backend Developer | Spring Boot | Microservices | MySQL | Apache Kafka

⭐ If you find this project useful, feel free to star the repository!
