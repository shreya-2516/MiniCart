
# MiniCart - Mini E-Commerce Marketplace

MiniCart is a web-based e-commerce application developed using Java and Spring Boot. It allows customers to browse products, add products to their cart, and place orders. It also provides an admin dashboard to manage products, orders, and customers.

## Features

### Customer Features
- Customer registration and login
- Secure authentication using Spring Security
- Browse available products
- Add products to cart
- Update product quantities and remove items
- Checkout and place orders
- View personal order history
- View order details
- Cancel orders

### Admin Features
- Admin login with role-based redirection
- Admin dashboard
- Add, update, and delete products
- View all customer orders
- View registered customers
- Dashboard statistics

### Security Features
- Role-based authorization (ADMIN and CUSTOMER)
- BCrypt password encryption
- Customer-specific shopping carts
- Order ownership validation
- Environment variables for database credentials

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming |
| Spring Boot | Application framework |
| Spring Data JPA | Database operations |
| Spring Security | Authentication and authorization |
| MySQL | Database |
| Thymeleaf | Server-side UI |
| HTML & CSS | Frontend |
| Bootstrap 5 | Responsive design |
| Maven | Dependency management |
| Postman | API testing |

## Project Structure

- config - Security configuration
- controller - Application controllers
- entity - JPA entities
- repository - Database repositories
- service - Business logic
- resources/templates - Thymeleaf pages
- resources/static - CSS, JavaScript and images

## Database Configuration

1. Create a MySQL database named `minicart_db`.
2. Configure your database credentials using environment variables.

Required environment variables:

- DB_USERNAME
- DB_PASSWORD

Update `application.yaml` with the appropriate database configuration.

## How to Run the Project

1. Clone this repository.
2. Open the project in IntelliJ IDEA.
3. Make sure Java 21, Maven and MySQL are installed.
4. Create the `minicart_db` database.
5. Set the DB_USERNAME and DB_PASSWORD environment variables.
6. Run `MinicartApplication.java`.
7. Open your browser and visit:

   http://localhost:8080

## Application Roles

**ADMIN**
- Manage products
- View customer orders
- Manage registered customers
- Access admin dashboard

**CUSTOMER**
- Browse products
- Manage shopping cart
- Place orders
- View and cancel personal orders

## Future Enhancements

- Online payment integration
- Product search and filtering
- Product reviews and ratings
- Order status tracking


---

## Screenshots

### 1. Customer Homepage
![Customer Homepage](screenshots/homepage.png)

### 2. Shopping Cart
![Shopping Cart](screenshots/cart.png)

### 3. Checkout Page
![Checkout Page](screenshots/checkout.png)

### 4. Admin Dashboard
![Admin Dashboard](screenshots/admin-dasboard.png)

### 5. Admin Product Management
![Admin Product Management](screenshots/admin-products.png)

