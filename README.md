# Task 1 – Landing Page + Contact Form (Full Stack)
> Maincrafts Java Full Stack Web Development Internship

---

## Project Structure

```
fullstack-task1/
├── frontend/
│   └── index.html          ← Modern landing page + contact form
│
└── backend/
    ├── pom.xml                                      ← Maven dependencies
    └── src/main/
        ├── java/com/maincrafts/contact/
        │   ├── ContactApplication.java              ← Spring Boot entry point
        │   └── ContactController.java               ← POST /contact handler
        └── resources/
            └── application.properties               ← Server config (port 8080)
```

---

## Prerequisites

| Tool | Version |
|------|---------|
| Java JDK | 17 or higher |
| Maven | 3.8 or higher |
| Any modern browser | Chrome / Firefox / Edge |

---

## How to Run

### Step 1 — Start the Spring Boot Backend

```bash
cd backend
mvn spring-boot:run
```

You should see:
```
Tomcat started on port(s): 8080 (http)
Started ContactApplication in X.XXX seconds
```

Verify it's working:
```
GET http://localhost:8080/health
→ "Backend is up and running!"
```

### Step 2 — Open the Frontend

Simply open the HTML file in your browser:

```bash
# macOS
open frontend/index.html

# Windows
start frontend/index.html

# Linux
xdg-open frontend/index.html
```

Or drag-and-drop `frontend/index.html` into your browser.

### Step 3 — Submit the Contact Form

1. Fill in Name, Email, Message
2. Click **Send Message**
3. Check the backend console — you'll see:

```
==============================================
 NEW CONTACT FORM SUBMISSION
==============================================
 Name    : John Doe
 Email   : john@example.com
 Message : Hello, this is a test message!
==============================================
```

---

## API Reference

### `POST /contact`

Handles contact form submissions.

**Content-Type:** `application/x-www-form-urlencoded`

| Parameter | Type   | Required | Description          |
|-----------|--------|----------|----------------------|
| name      | String | ✅       | Submitter's name     |
| email     | String | ✅       | Submitter's email    |
| message   | String | ✅       | Message text         |

**Response:** Plain text confirmation string.

---

### `GET /health`

Quick health-check endpoint.

**Response:** `"Backend is up and running!"`

---

## How It Works (Full-Stack Flow)

```
User fills form
      │
      ▼
Browser sends POST request
  → URL: http://localhost:8080/contact
  → Body: name=...&email=...&message=...
      │
      ▼
Spring Boot ContactController.handleContact()
  → Reads @RequestParam values
  → Prints to console
  → Returns confirmation string
      │
      ▼
Browser displays success message
```

---

## Build a Runnable JAR (Optional)

```bash
cd backend
mvn package
java -jar target/contact-backend-1.0.0.jar
```

---

## Skills Demonstrated

- ✅ HTML & CSS — modern, responsive landing page
- ✅ HTML Form handling with POST method
- ✅ Spring Boot project setup with Maven
- ✅ `@RestController` and `@PostMapping`
- ✅ `@RequestParam` to read form fields
- ✅ `@CrossOrigin` for frontend-backend communication
- ✅ Full-stack data flow understanding
