
# Student Management API

A lightweight, high-performance Spring Boot REST API that performs full CRUD operations on Student resources using an in-memory database configuration.

## Features
- **Create**: Add new students with auto-generated IDs via `POST`.
- **Read**: Fetch specific student details using `@PathVariable` via `GET`.
- **Update**: Modify existing student attributes via `PUT`.
- **Delete**: Remove records safely from the memory store via `DELETE`.
- **Zero Database Overhead**: Built using internal collection mapping for instant local testing.

## Tech Stack
- Java 17+
- Spring Boot (Web)
- Apache Maven
