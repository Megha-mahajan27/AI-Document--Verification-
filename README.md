\# AI Document Verification System



A Java Spring Boot backend application designed to manage, verify, and track uploaded documents through REST APIs, secure authentication, SHA-256 based file integrity checking, and audit logging.



\## 1. Project Overview



Organizations receive many documents during application processing. Manually managing and checking these documents can be time-consuming and difficult to track.



The AI Document Verification System provides a backend platform to upload documents, manage document records, perform verification operations, check file integrity, and maintain an audit trail.



The system helps administrators manage document verification activities in a structured and secure way.



\*\*Project Type:\*\* Backend Application  

\*\*Architecture:\*\* RESTful API  

\*\*Database:\*\* MySQL  

\*\*Testing:\*\* Postman



\## 2. Why This Project Is Useful



This project is useful for organizations that need to manage documents submitted by applicants or customers.



Some practical use cases include:



\- Educational institutions checking submitted certificates.

\- Companies managing employee or applicant documents.

\- Financial organizations managing customer documents.

\- Application-processing systems that need document verification records.

\- Administrative teams that need document activity tracking.



\## 3. Main Features



\### User Authentication and Security

\- User login using REST APIs.

\- JWT-based authentication.

\- Protected API endpoints.

\- Role-based access control where configured.



\### Document Management

\- Upload documents through REST APIs.

\- Associate documents with applications.

\- Retrieve documents associated with an application.

\- Manage document verification status.



\### Document Authenticity and Integrity

\- SHA-256 hashing for document integrity checking.

\- Authenticity-check functionality.

\- Helps identify whether a stored document has been modified by comparing its integrity information.



\### Application and Verification Management

\- Manage application-related document records.

\- Verify submitted documents.

\- Maintain verification status.

\- Support application decision and compliance-related operations.



\### Audit Logging

\- Record document-related activities.

\- Maintain an audit history.

\- Retrieve audit records through REST APIs.



\## 4. Technologies Used



| Technology | Purpose |

|---|---|

| Java 23 | Backend programming |

| Spring Boot | Application development |

| Spring Security | API security |

| JWT | Authentication |

| Spring Data JPA / Hibernate | Database operations |

| MySQL | Relational database |

| Maven | Dependency and build management |

| REST APIs | Communication between clients and backend |

| SHA-256 | Document integrity checking |

| Postman | API testing |



\## 5. System Architecture



The application follows a layered Spring Boot architecture.



```mermaid

flowchart TD

&#x20;   A\[Client / Postman] --> B\[REST Controllers]

&#x20;   B --> C\[Spring Security and JWT]

&#x20;   C --> D\[Service Layer]

&#x20;   D --> E\[Document Processing and Verification]

&#x20;   E --> F\[SHA-256 Integrity Checking]

&#x20;   D --> G\[Repository Layer]

&#x20;   G --> H\[(MySQL Database)]

&#x20;   D --> I\[Audit Logging]

&#x20;   I --> G

```



\### Architecture Explanation



1\. \*\*Client Layer:\*\* Sends HTTP requests through Postman or another API client.

2\. \*\*Controller Layer:\*\* Receives requests and exposes REST endpoints.

3\. \*\*Security Layer:\*\* Handles authentication and authorization.

4\. \*\*Service Layer:\*\* Contains document management and verification business logic.

5\. \*\*Integrity Checking:\*\* Uses SHA-256 to check document integrity.

6\. \*\*Repository Layer:\*\* Communicates with the MySQL database through JPA.

7\. \*\*Audit Layer:\*\* Maintains records of relevant system activities.



\## 6. How the Project Works



The general document verification workflow is:



1\. The user logs in through the authentication API.

2\. The backend authenticates the user and provides a JWT token.

3\. The user uploads a document associated with an application.

4\. The backend processes and stores the document and its related information.

5\. The document can be retrieved using its application ID.

6\. The verification API updates its verification status.

7\. The authenticity-check API performs an integrity check using SHA-256.

8\. Relevant activities are maintained through audit logging.

9\. Administrators can retrieve audit records.



\## 7. API Endpoints



Base URL:



`http://localhost:8082`



| Method | Endpoint | Purpose |

|---|---|---|

| POST | `/api/auth/login` | User login |

| POST | `/api/documents/upload/{applicationId}` | Upload a document |

| GET | `/api/documents/application/{applicationId}` | Retrieve application documents |

| PUT | `/api/documents/{documentId}/verify?status=VERIFIED` | Update document verification status |

| PUT | `/api/documents/{documentId}/authenticity-check` | Check document integrity |

| GET | `/api/audit/all` | Retrieve audit records |



Note: The IDs above are example IDs. Use IDs that exist in your database.



\## 8. How to Use the Project



\### Step 1: Login



Send a POST request:



`POST /api/auth/login`



Provide the login credentials in the request body according to the LoginRequest DTO.



After successful authentication, use the returned JWT token for protected APIs.



\### Step 2: Upload a Document



Send a POST request:



`POST /api/documents/upload/1`



In Postman:

\- Select Body.

\- Choose form-data.

\- Add `file` as a File field.

\- Add `documentType` as a text field.

\- Select the document to upload.

\- Add the Bearer token if authentication is required.



\### Step 3: Retrieve Documents



Send a GET request:



`GET /api/documents/application/1`



This retrieves the documents associated with the application.



\### Step 4: Verify a Document



Send a PUT request:



`PUT /api/documents/12/verify?status=VERIFIED`



This updates the document verification status.



\### Step 5: Check Document Integrity



Send a PUT request:



`PUT /api/documents/12/authenticity-check`



This performs the SHA-256 based integrity check.



\### Step 6: View Audit Records



Send a GET request:



`GET /api/audit/all`



This retrieves the available audit records.



For protected endpoints, select Authorization → Bearer Token in Postman and provide the JWT token.



\## 9. Installation and Setup



\### Prerequisites



\- Java JDK 23

\- Maven

\- MySQL Server

\- Postman

\- Git



\### Clone the Repository



```bash

git clone https://github.com/Megha-mahajan27/AI-Document--Verification-.git

```



\### Navigate to the Project



```bash

cd AI-Document--Verification-

```



\### Configure MySQL



Create a database:



```sql

CREATE DATABASE document\_verification\_db;

```



Configure your database connection and JWT secret using local configuration or environment variables.



Do not commit actual database passwords, JWT secrets, or OAuth credentials to GitHub.



\### Run the Application



```bash

mvn clean install

```



```bash

mvn spring-boot:run

```



The application runs on port `8082` in the tested configuration.



\## 10. API Testing



The application was tested using Postman.



The tested operations include:



\- User login.

\- Document upload.

\- Document retrieval.

\- Document verification.

\- SHA-256 authenticity checking.

\- Audit record retrieval.



\*\*Testing result:\*\* 4/4 reported test checks passed in the completed Postman testing session.



\## 11. Project Benefits



\- Centralized document management.

\- Secure API access.

\- Reduced manual document-management work.

\- Document integrity checking.

\- Trackable verification operations.

\- Audit history for accountability.

\- Modular backend architecture.



\## 12. Future Enhancements



\- Integrate an actual OCR engine for automatic text extraction.

\- Integrate a trained machine learning model for document classification.

\- Add automated document field validation.

\- Add digital signature verification.

\- Generate downloadable verification reports.

\- Add notification functionality.



\## 13. Developer



\*\*Megha Mahajan\*\*



Java Backend Developer



GitHub: \[Megha-mahajan27](https://github.com/Megha-mahajan27)



Project Repository: \[AI Document Verification System](https://github.com/Megha-mahajan27/AI-Document--Verification-)



\---



\*\*Note:\*\* This project is a backend document-management and verification system. SHA-256 integrity checking helps detect file changes; it does not independently prove that a document was issued by a genuine authority.

