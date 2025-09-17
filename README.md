# File Upload Service

A Spring Boot service to **upload, process, and retrieve files** (`.txt` and `.csv`).
The service counts lines and words in uploaded files and stores the metadata in an in-memory database.

---

## **Project Structure**

```
file-upload-service/
│
├─ src/main/java/com/example/fileuploadservice/
│  ├─ controller/FileController.java
│  ├─ service/FileService.java
│  ├─ service/FileServiceImpl.java
│  ├─ repository/FileDatabase.java
│  ├─ dao/FileData.java
│  ├─ dao/FileFormat.java
│  ├─ exception/FileProcessingException.java
│  └─ exception/GlobalExceptionHandler.java
├─ src/main/resources/application.properties
├─ pom.xml
└─ README.md
```

---

## **Prerequisites**

* Java 17+
* Maven 3.8+
* Optional: Postman or curl to test API

---

## **Build & Run**

1. **Clone the repository**

```bash
git clone https://github.com/yourusername/file-upload-service.git
cd file-upload-service
```

2. **Build with Maven**

```bash
mvn clean install
```

3. **Run the application**

```bash
mvn spring-boot:run
```

4. **Server will start at**: `http://localhost:8080`

---

## **API Documentation**

### **1. Upload File**

`POST /api/files/upload`

**Description:** Upload a `.txt` or `.csv` file, process it, and return a unique `fileId`.

**Request (multipart/form-data):**

| Parameter | Type | Description                   |
| --------- | ---- | ----------------------------- |
| file      | file | File to upload (.txt or .csv) |

**Response (200 OK):**

```json
{
  "fileId": "123e4567-e89b-12d3-a456-426614174000",
  "message": "File uploaded and processed successfully."
}
```

**Error Responses:**

* `400` → Invalid file type or empty file.
* `500` → File processing error.

**cURL Example:**

```bash
curl -X POST "http://localhost:8080/api/files/upload" \
  -H "Content-Type: multipart/form-data" \
  -F "file=@/path/to/file.txt"
```

---

### **2. Get All Files**

`GET /api/files/all`

**Description:** Retrieves metadata of all uploaded files.

**Response (200 OK):**

```json
[
  {
    "id": "123e4567-e89b-12d3-a456-426614174000",
    "fileName": "file1.txt",
    "lineCount": 10,
    "wordCount": 100
  }
]
```

**cURL Example:**

```bash
curl -X GET "http://localhost:8080/api/files/all"
```

---

### **3. Get File by ID**

`GET /api/files/{id}`

**Description:** Retrieves metadata of a file by its unique `id`.

**Path Parameters:**

| Parameter | Type   | Description    |
| --------- | ------ | -------------- |
| id        | string | Unique file ID |

**Response (200 OK):**

```json
{
  "id": "123e4567-e89b-12d3-a456-426614174000",
  "fileName": "example.txt",
  "lineCount": 10,
  "wordCount": 50
}
```

**Error Response:**

* `404` → File not found.

**cURL Example:**

```bash
curl -X GET "http://localhost:8080/api/files/123e4567-e89b-12d3-a456-426614174000"
```

---

## **Swagger/OpenAPI JSON**

You can import this into Postman or Swagger UI:

```json
{
  "openapi": "3.0.3",
  "info": {
    "title": "File Upload Service API",
    "description": "API for uploading, processing, and retrieving files (.txt and .csv)",
    "version": "1.0.0"
  },
  "servers": [
    { "url": "http://localhost:8080/api/files" }
  ],
  "paths": {
    "/upload": { "post": { "summary": "Upload file" } },
    "/all": { "get": { "summary": "Get all files" } },
    "/{id}": { "get": { "summary": "Get file by ID" } }
  }
}
```

> You can create a `swagger.html` in the project and link this JSON to render interactive docs.

---

## **Error Handling**

* **No file uploaded** → 400 Bad Request
* **Unsupported file type** → 400 Bad Request
* **Processing error** → 500 Internal Server Error
* All exceptions are logged with SLF4J for debugging.

---

## **Testing**

Run tests with Maven:

```bash
mvn test
```

* Ensure your `FileService` and `FileController` beans are properly injected.
* Tests cover file validation, processing, and retrieval.

---

## **License**

MIT License © 2025
