# ConnectSphere — Smart Contact Management System

**ConnectSphere** is a full-stack, cloud-based contact management platform built with **Spring Boot**, **Spring Security**, **OAuth2**, and **MySQL**. It allows users to securely store, organize, search, and manage personal and professional contacts from anywhere with cloud image hosting and multi-provider authentication.

---

## Key Features

* **Multi-Provider Authentication & Security:**
  * Standard email/password registration and login secured with **Spring Security** and BCrypt password hashing.
  * One-click social authentication via **Google OAuth2** and **GitHub OAuth2**.
  * Role-based access control protecting user dashboards and contact endpoints.
* **Complete Contact Management (CRUD):**
  * Add, view, update, and delete contacts with fields for phone numbers, emails, addresses, social links, descriptions, and favorite status.
  * Server-side pagination and multi-field search (by name, email, or phone number) powered by **Spring Data JPA**.
* **Cloud Image Hosting:**
  * Integrated **Cloudinary API** for uploading, storing, and serving contact profile pictures seamlessly.
* **Responsive Modern UI:**
  * Built with **Thymeleaf**, **Tailwind CSS**, and **Flowbite** components featuring dark/light mode support and interactive modals.

---

## Tech Stack

| Layer | Technologies |
| :--- | :--- |
| **Backend** | Java 21, Spring Boot, Spring MVC, Spring Data JPA, Lombok |
| **Security** | Spring Security, OAuth2 Client (Google & GitHub) |
| **Frontend** | Thymeleaf, HTML5, Tailwind CSS, Flowbite, JavaScript |
| **Database** | MySQL |
| **Cloud & Tools** | Cloudinary API, Maven, Git & GitHub |

---

## Project Structure

```text
src/main/java/com/scm/
├── config/          # Spring Security, OAuth2 success handlers & Cloudinary config
├── controllers/     # Web & user dashboard controllers
├── entities/        # JPA entities (User, Contact, SocialLink, Providers)
├── forms/           # DTOs & Jakarta validation forms
├── helpers/         # Session message helpers & utility classes
├── repositories/    # Spring Data JPA repositories with custom search queries
└── services/        # Business logic interfaces & implementations
