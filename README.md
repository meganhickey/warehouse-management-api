# Warehouse Inventory & Order Priority System

## Project Overview

A Spring Boot REST API that manages warehouse products, customers, orders and order items. The application uses a Binary Search Tree to organize order priorities and insertion sort to sort products by price and stock.

## Technologies Used

- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Docker
- Maven
- JUnit 5
- Postman
- Git and GitHub

## Database Relationships

- One Customer to Many Orders
- One Order to Many OrderItems
- One Product to Many OrderItems

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /products | Retrieve all products |
| POST | /products | Create a product |
| GET | /products/sorted?by=price | Sort products by price |
| GET | /products/sorted?by=stock | Sort products by stock |
| GET | /customers | Retrieve all customers |
| POST | /customers | Create a customer |
| GET | /orders | Retrieve all orders |
| POST | /orders | Create an order |
| GET | /orders/priority/inorder | Retrieve orders by priority |
| GET | /orders/priority/highest | Retrieve highest priority order |
| GET | /orders/priority/lowest | Retrieve lowest priority order |
| GET | /orderitems | Retrieve all order items |
| POST | /orderitems | Create an order item |

## Data Structures and Algorithms

### Binary Search Tree

A custom BST organizes orders based on their priority level. Lower priorities are placed on the left, while higher or equal priorities are placed on the right.

### Insertion Sort

A manual insertion sort algorithm sorts products by price and stock in ascending order without using built-in sorting methods.

## Running the Application

1. Clone the repository.
2. Open the project in IntelliJ.
3. Start a MySQL database using Docker.
4. Create a database named `warehouse_db` and configure it to use port 3308.
5. Set the `DB_PASSWORD` environment variable to your MySQL password.
6. Run the Spring Boot application.
7. Test the endpoints using Postman at `http://localhost:8080`.

## Testing

Three JUnit tests were implemented:

- BST inorder traversal and duplicate priorities.
- BST highest and lowest priorities.
- Insertion sort by price and stock.

API endpoints and input validation were also tested using Postman.

## Documentation

Application theory questions and AI usage disclosure can be found in `THEORY.md`.