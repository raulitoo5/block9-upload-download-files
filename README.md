# 9.2 File Upload and Download 📂

## Description

In this exercise, I created a standalone Spring Boot application 
to upload and download files. Files are stored in the 
filesystem, while their metadata is persisted in an H2 
database. The goal was to implement a simple API that allows 
file management with category metadata and secure access.

## Technologies Used 🛠️
 - Java 17
 - Spring Boot 3
 - Spring Web MVC
 - H2 Database (in-memory)
 - Maven
 - Postman (for testing endpoints)

## 💻 Installation
### Clone the repository

```sh
git clone <repository-url>
cd block9-upload-download-files
```

### Build the project
```sh
mvn clean install
```

### Run the application
```sh
mvn spring-boot:run
```

The application will start at:
http://localhost:8080


H2 Console: http://localhost:8080/h2-console


### Functional Requirements

 - Upload files with a category as metadata.
 - Store files in the filesystem at a default path:

```
private static final String DEFAULT_DIRECTORY = "C:/temp-files";
```

Save file metadata in the database with the entity File containing:
```
 - id

 - filename

 - uploadDate

 - category
```
Download a file by:

 - ID (GET /files/{id})

 - Name (GET /files/name/{filename})`)

Return the File object as a response upon uploading.

| Method | Route | Description |
|--------|-------|-------------|
| GET    | /users | Get all users |
| POST   | /users | Create a new user |
| PUT    | /users/{id} | Update user by ID |
| DELETE | /users/{id} | Delete user by ID |