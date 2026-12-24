# DirectEdge

A supply chain platform that connects farmers directly with businesses. Built with Java and Spring Boot.

## Tech Stack

- Java 21
- Spring Boot, Spring Data JPA
- MySQL

## Features so far

- Add, view, update and delete products
- Add stock to an existing product
- Clear 404 error when a product is not found

## Run locally

1. Install JDK 21 and MySQL.
2. Start MySQL (user `root`, empty password, or change `application.properties`).
3. Run: `.\mvnw spring-boot:run`
4. Open `http://localhost:8080/products`

## API

| Method | URL | What it does |
| --- | --- | --- |
| GET | /products | List all products |
| POST | /products | Add a product |
| PUT | /products/{id} | Update a product |
| DELETE | /products/{id} | Delete a product |
| PATCH | /products/{id}/add-stock?amount=25 | Add stock |

## Coming next

Login with roles, orders, tests, Docker, live demo.
