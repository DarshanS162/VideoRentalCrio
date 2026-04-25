# Video Rental System API

A simple REST API built with Spring Boot to manage an online video rental system with authentication and role-based authorization.

---

## 🚀 Tech Stack

* Java, Spring Boot
* Spring Security (Basic Auth)
* Spring Data JPA
* Postgresql
* Lombok

---

## 🔐 Authentication

* Uses **Basic Auth**
* No login API required
* Credentials sent in every request

---

##  Roles

* **CUSTOMER** → View videos
* **ADMIN** → Manage videos (CRUD)

---

##  Endpoints

### Public

* `POST /api/auth/register`

### Authenticated

* `GET /api/videos`
* `GET /api/videos/{id}`

### Admin Only

* `POST /api/videos/admin`
* `PUT /api/videos/admin/{id}`
* `DELETE /api/videos/admin/{id}`

---

## Example

curl -X GET http://localhost:8080/api/videos \
-u user@gmail.com:1234
```

---

## ⚙️ Run

./gradlew build

* Passwords are stored using BCrypt
* Basic Auth used for simplicity
