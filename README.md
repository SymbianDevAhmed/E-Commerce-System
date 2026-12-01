
# 🛒 E-Commerce System – Java

<p align="center">
  A Java-based e-commerce application integrating object-oriented design, SQL Server persistence, a local HTTP API, a browser-based shopping interface, and multiple levels of software testing.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 21"/>
  <img src="https://img.shields.io/badge/Maven-Build_Tool-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven"/>
  <img src="https://img.shields.io/badge/SQL_Server-Database-CC2927?style=for-the-badge" alt="SQL Server"/>
  <img src="https://img.shields.io/badge/OOP-Object--Oriented_Programming-3776AB?style=for-the-badge" alt="OOP"/>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/DEPI-Graduation_Project-1F4E78?style=flat-square" alt="DEPI Graduation Project"/>
  <img src="https://img.shields.io/badge/Track-Software_Testing-6D28D9?style=flat-square" alt="Software Testing"/>
  <img src="https://img.shields.io/badge/Interface-Console_%26_Web-2E7D32?style=flat-square" alt="Console and Web"/>
</p>

---

## 📌 About the Project

The **E-Commerce System** is a graduation project developed as part of the **Digital Egypt Pioneers Initiative (DEPI) – Software Testing Track**.

The project combines Java development, Object-Oriented Programming (OOP), relational database integration, HTTP API development, browser-based interaction, and software testing within a simulated e-commerce environment.

The application provides two interfaces:

- An interactive console application supporting product browsing, shopping cart management, checkout, order history, and order status management.
- A browser-based shop supporting product browsing, single-product-type checkout, customer selection, and order history retrieval.

Both interfaces interact with a shared SQL Server database, allowing product inventory and customer orders to remain available across application sessions.

The project demonstrates the relationship between software development, business logic, data persistence, and quality assurance throughout an application workflow.

---

## ✨ Key Features

- 👤 **Customer Selection** — Select existing customers to perform shopping operations and retrieve their order history.
- 📦 **Product Catalogue** — Browse electronics and clothing products with original prices, discounted prices, and available stock.
- 🛒 **Shopping Cart** — Add products, remove products, update quantities, and calculate cart totals through the console.
- 💰 **Discount Calculation** — Apply product-specific discount rules through polymorphic behaviour.
- 🧾 **Transactional Checkout** — Persist orders and order items while updating inventory within a single SQL Server transaction.
- 🔐 **Stock Validation** — Reject quantities exceeding available stock and prevent negative inventory.
- 📋 **Persistent Order History** — Retrieve previously recorded customer orders from SQL Server.
- 🚚 **Order Lifecycle Management** — Confirm, ship, deliver, or cancel orders according to valid status transitions.
- 🌐 **Local HTTP API** — Expose product, order history, and checkout functionality through HTTP endpoints.
- 🖥️ **Browser Shop** — Interact with the application through an HTML and JavaScript interface.
- ⚠️ **Exception Handling** — Handle invalid operations using custom Java exceptions and HTTP error responses.
- 🧪 **Software Testing** — Validate cart logic, API behaviour, and browser workflows using JUnit, Postman, and Selenium.

---

## 🧠 OOP & Java Concepts Applied

| Concept | Implementation |
|---|---|
| **Classes and Objects** | Represent products, customers, carts, and orders as Java objects. |
| **Encapsulation** | Maintain object attributes within their respective classes using private fields and controlled methods. |
| **Abstraction** | Define common product attributes and abstract discount behaviour in `Product`. |
| **Inheritance** | Extend `Product` through `Electronics` and `Clothing`. |
| **Polymorphism** | Execute product-specific discount calculations through common `Product` references. |
| **Method Overriding** | Implement specialised discount and product information behaviour. |
| **Constructor Chaining** | Initialise inherited product attributes using `super()`. |
| **Composition** | Create and maintain a shopping cart within each customer object. |
| **Association** | Establish relationships between customers, products, cart items, and orders. |
| **Collections** | Manage dynamic object collections using `List` and `ArrayList`. |
| **Enums** | Represent order lifecycle states using `OrderStatus`. |
| **Exception Handling** | Implement custom exceptions for invalid cart and inventory operations. |
| **Records** | Represent API responses and database order summaries using Java records. |
| **Streams and Lambda Expressions** | Transform product data into API response objects and search collections. |
| **JDBC** | Connect Java application logic with SQL Server. |
| **Transactions** | Maintain consistency between orders, order items, and inventory updates. |

---

## 🛠️ Technologies & Tools

<p align="center">
  <img src="https://img.shields.io/badge/IntelliJ_IDEA-IDE-000000?style=for-the-badge&logo=intellijidea&logoColor=white" alt="IntelliJ IDEA"/>
  <img src="https://img.shields.io/badge/JDBC-Database_Access-1F4E78?style=for-the-badge" alt="JDBC"/>
  <img src="https://img.shields.io/badge/Jackson-JSON-3776AB?style=for-the-badge" alt="Jackson"/>
  <img src="https://img.shields.io/badge/HTML5-Frontend-E34F26?style=for-the-badge&logo=html5&logoColor=white" alt="HTML5"/>
  <img src="https://img.shields.io/badge/JavaScript-Frontend-F7DF1E?style=for-the-badge&logo=javascript&logoColor=black" alt="JavaScript"/>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/JUnit_5-Unit_Tests-25A162?style=for-the-badge&logo=junit5&logoColor=white" alt="JUnit 5"/>
  <img src="https://img.shields.io/badge/Postman-API_Testing-FF6C37?style=for-the-badge&logo=postman&logoColor=white" alt="Postman"/>
  <img src="https://img.shields.io/badge/Selenium-Browser_Testing-43B02A?style=for-the-badge&logo=selenium&logoColor=white" alt="Selenium"/>
  <img src="https://img.shields.io/badge/Git-Version_Control-F05032?style=for-the-badge&logo=git&logoColor=white" alt="Git"/>
  <img src="https://img.shields.io/badge/GitHub-Repository-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub"/>
</p>

### Technology Stack

| Technology | Version | Purpose |
|---|---|---|
| Java | 21 | Application development |
| Apache Maven | — | Build and dependency management |
| Microsoft SQL Server | — | Relational database |
| JDBC Driver | 13.6.2.jre11 | Database connectivity |
| Java HttpServer | JDK 21 | Local HTTP server |
| Jackson Databind | 2.21.4 | JSON processing and serialisation |
| HTML and JavaScript | — | Browser-based user interface |
| JUnit Jupiter | 5.13.4 | Java unit tests and test execution |
| Selenium WebDriver | 4.54.0 | Browser automation testing |
| Maven Surefire | 3.5.4 | Maven test execution |
| Postman | — | API testing |
| SSMS | — | SQL Server management |
| IntelliJ IDEA | — | Development environment |
| Git & GitHub | — | Version control |

---

## 📂 Project Structure

```text
E-Commerce-System/
├── postman/
│   └── E-Commerce API.postman_collection.json
├── sql/
│   ├── 00-create-database.sql
│   ├── 01-products.sql
│   ├── 02-orders.sql
│   └── 03-customers.sql
├── src/
│   ├── main/
│   │   ├── java/org/example/
│   │   │   ├── Main.java
│   │   │   ├── ApiServer.java
│   │   │   ├── ProductRepository.java
│   │   │   ├── OrderRepository.java
│   │   │   ├── Product.java
│   │   │   ├── Electronics.java
│   │   │   ├── Clothing.java
│   │   │   ├── Cart.java
│   │   │   ├── CartItem.java
│   │   │   ├── Customer.java
│   │   │   ├── Order.java
│   │   │   ├── OrderStatus.java
│   │   │   ├── EmptyCartException.java
│   │   │   ├── InsufficientStockException.java
│   │   │   └── ProductNotFoundException.java
│   │   └── resources/
│   │       └── shop.html
│   └── test/
│       └── java/org/example/
│           ├── CartTest.java
│           ├── ShopUiIT.java
│           └── CheckoutUiIT.java
├── .idea/
├── .gitignore
├── pom.xml
└── README.md
```

### Application Class Responsibilities

| Class | Responsibility |
|---|---|
| [`Main`](src/main/java/org/example/Main.java) | Console application entry point and user interaction. |
| [`ApiServer`](src/main/java/org/example/ApiServer.java) | HTTP routing, request validation, JSON responses, and browser shop delivery. |
| [`ProductRepository`](src/main/java/org/example/ProductRepository.java) | Database connectivity and product retrieval. |
| [`OrderRepository`](src/main/java/org/example/OrderRepository.java) | Transactional checkout, persistent order history, and order status updates. |
| [`Product`](src/main/java/org/example/Product.java) | Abstract base class defining common product attributes and behaviour. |
| [`Electronics`](src/main/java/org/example/Electronics.java) | Electronics product model with warranty information and discount rules. |
| [`Clothing`](src/main/java/org/example/Clothing.java) | Clothing product model with size information and discount rules. |
| [`Cart`](src/main/java/org/example/Cart.java) | Shopping cart management and total calculation. |
| [`CartItem`](src/main/java/org/example/CartItem.java) | Associates a product with its selected quantity. |
| [`Customer`](src/main/java/org/example/Customer.java) | Customer information and shopping cart ownership. |
| [`Order`](src/main/java/org/example/Order.java) | Order items, total amount, customer association, and status transition rules. |
| [`OrderStatus`](src/main/java/org/example/OrderStatus.java) | Defines the supported order lifecycle states. |

### Supporting Components

| Component | Responsibility |
|---|---|
| `EmptyCartException` | Handles checkout attempts involving an empty cart. |
| `InsufficientStockException` | Handles requested quantities exceeding available inventory. |
| `ProductNotFoundException` | Handles unavailable product references in supported cart operations. |
| `shop.html` | Provides the browser-based shopping interface. |
| `pom.xml` | Defines Java compiler settings, dependencies, and test configuration. |
| `sql/` | Contains database creation, schema, and sample data scripts. |
| `postman/` | Contains the API testing collection. |
| `src/test/` | Contains Java unit tests and browser automation tests. |

---

## 🔗 System Architecture

The application separates user interaction, domain logic, database access, and data storage into distinct responsibilities.

```mermaid
graph TD
    A["Console User"] --> B["Main"]
    C["Browser User"] --> D["Shop HTML and JavaScript"]
    D --> E["ApiServer"]
    F["Postman"] --> E
    B --> G["Java Domain Models"]
    E --> G
    B --> H["Repository Classes"]
    E --> H
    H --> I["JDBC"]
    I --> J["SQL Server"]
```

### Architectural Responsibilities

| Layer | Components | Responsibility |
|---|---|---|
| Presentation | `Main`, `shop.html` | Console and browser interaction. |
| HTTP Interface | `ApiServer` | Request handling, validation, and response generation. |
| Domain Model | `Product`, `Cart`, `Customer`, `Order` | Business rules and object relationships. |
| Data Access | `ProductRepository`, `OrderRepository` | Database queries and transactional operations. |
| Persistence | SQL Server | Persistent customer, product, and order data. |
| Testing | JUnit, Postman, Selenium | Verification of application behaviour at different levels. |

The project uses a lightweight architecture without Spring Boot or an external web application framework.

---

## 🧩 UML Class Diagram

```mermaid
classDiagram
    direction TB
    Product <|-- Electronics
    Product <|-- Clothing
    Customer --> Cart : owns
    Customer --> Order : history
    Cart --> CartItem : contains
    CartItem --> Product : references
    Order --> CartItem : records
    Order --> Customer : belongs to
    Order --> OrderStatus : status
```

The abstract `Product` class provides shared product behaviour, while `Electronics` and `Clothing` implement their own discount calculations.

A customer owns a shopping cart containing cart items. Each cart item references a product and stores its requested quantity.

An order creates a snapshot of the cart entries and their quantities when checkout is performed.

---

## 🗄️ Database Design

The application uses a relational SQL Server database named:

```text
ECommerceSystem
```

The database contains four main tables.

| Table | Purpose |
|---|---|
| `Customers` | Stores customer identifiers, names, and email addresses. |
| `Products` | Stores product information, prices, types, and inventory quantities. |
| `Orders` | Stores customer orders, lifecycle status, total amounts, and creation timestamps. |
| `OrderItems` | Stores purchased products, quantities, and discounted unit prices for each order. |

### Entity Relationship Diagram

```mermaid
erDiagram
    CUSTOMERS ||--o{ ORDERS : places
    ORDERS ||--o{ ORDER_ITEMS : contains
    PRODUCTS ||--o{ ORDER_ITEMS : referenced_by

    CUSTOMERS {
        int CustomerId PK
        string CustomerName
        string Email
    }

    PRODUCTS {
        int ProductId PK
        string ProductName
        decimal Price
        int Stock
        string ProductType
        int WarrantyMonths
        string ClothingSize
    }

    ORDERS {
        int OrderId PK
        int CustomerId FK
        string OrderStatus
        decimal Total
        datetime CreatedAt
    }

    ORDER_ITEMS {
        int OrderId PK, FK
        int ProductId PK, FK
        int Quantity
        decimal UnitPrice
    }
```

The `OrderItems` table uses a composite primary key consisting of `OrderId` and `ProductId`.

The database schema permits zero or more line items per order, while the application requires a non-empty cart before checkout.

### Database Integrity

The database implements:

- Primary keys for identifying records.
- Foreign keys connecting customers, orders, and products.
- A composite primary key for order items.
- Unique customer email addresses.
- Non-negative product prices and stock quantities.
- Positive order item quantities.
- Valid order status values.
- Database-generated order identifiers.
- UTC order creation timestamps.

### Database Scripts

| Script | Responsibility |
|---|---|
| [`00-create-database.sql`](sql/00-create-database.sql) | Creates the application database. |
| [`01-products.sql`](sql/01-products.sql) | Creates the products table and inserts sample inventory. |
| [`02-orders.sql`](sql/02-orders.sql) | Creates the orders and order items tables. |
| [`03-customers.sql`](sql/03-customers.sql) | Creates the customers table, inserts sample customers, and establishes the customer-order foreign key. |

---

## 📦 Product Catalogue

The initial database contains three sample products.

| ID | Product | Category | Original Price | Discount | Final Price | Initial Stock |
|---:|---|---|---:|---:|---:|---:|
| 1 | Laptop | Electronics | 30,000.00 | 10% | 27,000.00 | 5 |
| 2 | Smart Phone | Electronics | 15,000.00 | 10% | 13,500.00 | 10 |
| 3 | T-Shirt | Clothing | 500.00 | 15% | 425.00 | 20 |

Stock values represent the initial seeded database. Available quantities change after successful purchases.

### Discount Calculation

The `Product` class defines abstract discount behaviour:

```java
public abstract double calculateDiscount();

public double getFinalPrice() {
    return price - calculateDiscount();
}
```

The `Electronics` class implements a 10% discount:

```java
@Override
public double calculateDiscount() {
    return getPrice() * 0.10;
}
```

The `Clothing` class implements a 15% discount:

```java
@Override
public double calculateDiscount() {
    return getPrice() * 0.15;
}
```

This demonstrates runtime polymorphism by allowing different product categories to provide their own discount calculations.

### Price Calculation Rules

| Calculation | Formula |
|---|---|
| Discount Amount | Original Price × Discount Rate |
| Final Unit Price | Original Price − Discount Amount |
| Item Subtotal | Final Unit Price × Quantity |
| Cart Total | Sum of all item subtotals |

---

## 👤 Sample Customers

The database setup scripts create five sample customers.

| Customer ID | Customer Name |
|---:|---|
| 1 | Ahmed |
| 2 | Nada |
| 3 | Amr |
| 4 | Makarious |
| 5 | Berta |

Both application interfaces support selecting an existing sample customer.

Customer selection is intended for local demonstration and does not represent an authentication or account management system.

---

## 🖥️ Console Interface

The console application provides nine menu options.

```text
==========================
     E-COMMERCE SYSTEM
==========================
1. View Products
2. Add Product to Cart
3. View Cart
4. Update Cart Quantity
5. Remove Product
6. Checkout
7. View Order History
8. Manage Order Status
9. Exit
==========================
```

### Available Operations

| Option | Operation | Description |
|---:|---|---|
| 1 | View Products | Display product information, prices, discounts, and stock. |
| 2 | Add Product to Cart | Select a product and quantity. |
| 3 | View Cart | Display selected products and calculated totals. |
| 4 | Update Cart Quantity | Modify an existing product quantity. |
| 5 | Remove Product | Remove an existing product from the cart. |
| 6 | Checkout | Create and persist an order. |
| 7 | View Order History | Retrieve saved customer orders from SQL Server. |
| 8 | Manage Order Status | Update the status of a saved order. |
| 9 | Exit | Terminate the console application. |

---

## 🌐 Browser Shop

The browser-based interface is served by the local Java HTTP server.

```text
http://127.0.0.1:8080/shop
```

The browser shop supports:

- Loading the product catalogue.
- Displaying discounted prices and current stock.
- Selecting a sample customer.
- Entering a product ID and purchase quantity.
- Submitting a checkout request.
- Displaying the checkout result.
- Loading customer-specific order history.
- Displaying validation and stock availability errors.

The browser interface uses the same application domain models and database persistence logic as the console application.

Unlike the console cart, the browser checkout currently supports one product type per request, with a selectable quantity.

---

## 🌐 API Endpoints

### Base URL

```text
http://127.0.0.1:8080
```

The API is implemented using Java's built-in `HttpServer` and Jackson for JSON processing.

| Method | Endpoint | Description | Success Response |
|---|---|---|---|
| `GET` | `/shop` | Retrieve the browser shop. | `200 OK` |
| `GET` | `/products` | Retrieve product prices and available inventory. | `200 OK` |
| `GET` | `/orders?customerId=1` | Retrieve customer-specific order history. | `200 OK` |
| `POST` | `/checkout` | Create an order for one product type. | `201 Created` |

### 1. Retrieve Products

```http
GET /products
```

Illustrative response for the initially seeded catalogue:

```json
[
  {
    "id": 1,
    "name": "Laptop",
    "price": 30000.0,
    "finalPrice": 27000.0,
    "stock": 5
  },
  {
    "id": 2,
    "name": "Smart Phone",
    "price": 15000.0,
    "finalPrice": 13500.0,
    "stock": 10
  },
  {
    "id": 3,
    "name": "T-Shirt",
    "price": 500.0,
    "finalPrice": 425.0,
    "stock": 20
  }
]
```

### 2. Retrieve Customer Order History

```http
GET /orders?customerId=1
```

Illustrative response after creating the first sample order:

```json
[
  {
    "id": 1,
    "status": "PENDING",
    "total": 54000.00
  }
]
```

Orders are returned in descending order by order ID.

### 3. Create an Order

```http
POST /checkout
Content-Type: application/json
```

Request body:

```json
{
  "customerId": 1,
  "productId": 1,
  "quantity": 2
}
```

Illustrative success response:

```json
{
  "orderId": 1,
  "customerId": 1,
  "status": "PENDING",
  "total": 54000.0
}
```

The actual order ID is generated by SQL Server.

### HTTP Status Codes

| Status Code | Description | Application Behaviour |
|---|---|---|
| `200 OK` | Successful retrieval | Returns product data, order history, or the browser page. |
| `201 Created` | Resource created | Returns successful checkout information. |
| `400 Bad Request` | Invalid request | Rejects invalid JSON, missing parameters, or invalid integer values. |
| `404 Not Found` | Resource not found | Handles invalid routes within registered contexts or unknown checkout customers and products. |
| `405 Method Not Allowed` | Unsupported HTTP method | Rejects unsupported methods for an endpoint. |
| `409 Conflict` | Stock conflict | Handles insufficient stock detected by cart validation. |
| `413 Content Too Large` | Request size exceeded | Rejects checkout request bodies larger than 4096 bytes. |
| `500 Internal Server Error` | Server-side failure | Handles database errors and other explicitly caught server failures. |

An insufficient-stock conflict detected during the database transaction is currently handled as a database error and may return `500` rather than `409`.

### Error Response Example

```json
{
  "error": "Insufficient stock"
}
```

---

## ⚙️ Checkout & Transaction Management

The checkout operation connects the domain model with SQL Server persistence.

### Checkout Workflow

```mermaid
sequenceDiagram
    participant U as User
    participant A as Application
    participant C as Cart
    participant R as OrderRepository
    participant DB as SQL Server

    U->>A: Request checkout
    A->>C: Validate selected items
    A->>R: Save checkout
    R->>DB: Begin transaction
    R->>DB: Insert order
    DB-->>R: Generated order ID
    R->>DB: Update product stock
    R->>DB: Insert order items

    alt All database operations succeed
        R->>DB: Commit transaction
        R-->>A: Return saved order
        A-->>U: Checkout successful
    else Database operation fails
        R->>DB: Roll back transaction
        R-->>A: Return error
        A-->>U: Checkout failed
    end
```

### Transaction Responsibilities

The checkout transaction performs the following operations:

1. Validate that the shopping cart is not empty.
2. Insert an order with `PENDING` status.
3. Retrieve the database-generated order ID.
4. Update stock for each purchased product.
5. Insert the corresponding order items.
6. Commit the transaction if all operations succeed.
7. Roll back the transaction if an operation fails.

The console application clears the shopping cart only after successful checkout.

### Atomic Stock Validation

Inventory is updated using a conditional SQL statement.

```sql
UPDATE dbo.Products
SET Stock = Stock - ?
OUTPUT INSERTED.Stock
WHERE ProductId = ? AND Stock >= ?
```

This condition prevents the database operation from reducing stock below zero.

If the update does not return a row, checkout fails and the transaction is rolled back.

### Transaction Control

```java
connection.setAutoCommit(false);
```

Successful operations are committed:

```java
connection.commit();
```

Failed operations trigger rollback:

```java
connection.rollback();
```

This approach maintains consistency between order records, order items, and inventory changes within the checkout transaction.

---

## 🚚 Order Lifecycle

The `OrderStatus` enum defines five supported order states.

```mermaid
graph LR
    A["PENDING"] --> B["CONFIRMED"]
    B --> C["SHIPPED"]
    C --> D["DELIVERED"]
    A --> E["CANCELLED"]
    B --> E
```

### Valid Status Transitions

| Current Status | Allowed Next Status |
|---|---|
| `PENDING` | `CONFIRMED`, `CANCELLED` |
| `CONFIRMED` | `SHIPPED`, `CANCELLED` |
| `SHIPPED` | `DELIVERED` |
| `DELIVERED` | None |
| `CANCELLED` | None |

Invalid status transitions are rejected through application-level validation.

Order status changes are currently supported through the console application and persisted in SQL Server.

Cancelling an order changes its status but does not automatically restore purchased inventory or initiate a refund.

---

## 🔐 Data Validation & Business Rules

| Validation Rule | Application Behaviour |
|---|---|
| Invalid product ID | Rejects or reports an unknown product. |
| Invalid customer ID | Rejects or reports an unknown customer during checkout. |
| Non-positive quantity | Rejects the requested quantity. |
| Insufficient stock | Rejects an invalid cart quantity or rolls back checkout. |
| Empty cart | Rejects order creation. |
| Negative product stock | Rejected by application validation and database constraints. |
| Negative product price | Rejected by application validation and database constraints. |
| Invalid JSON | Returns an HTTP validation error. |
| Oversized checkout body | Returns HTTP `413`. |
| Invalid order transition | Rejects the requested status change. |
| Concurrent order status change | Rejects an update if the expected existing status no longer matches. |
| Failed database operation during checkout | Attempts to roll back the transaction. |

The application uses parameterised SQL statements for operations involving customer-supplied values.

---

## ▶️ How to Run

### Prerequisites

- Windows with 64-bit Java Development Kit (JDK 21).
- IntelliJ IDEA.
- Apache Maven or IntelliJ IDEA's bundled Maven.
- Microsoft SQL Server running locally.
- SQL Server TCP/IP enabled on port `1433`.
- SQL Server Management Studio (SSMS).
- Google Chrome for browser automation testing.
- Postman Desktop for API testing.

### 1. Clone the Repository

```bash
git clone https://github.com/SymbianDevAhmed/E-Commerce-System.git
cd E-Commerce-System
```

### 2. Configure SQL Server

Connect through SSMS using:

```text
Server: tcp:localhost,1433
Authentication: Windows Authentication
```

Execute the SQL scripts in the following order:

1. [`00-create-database.sql`](sql/00-create-database.sql)
2. [`01-products.sql`](sql/01-products.sql)
3. [`02-orders.sql`](sql/02-orders.sql)
4. [`03-customers.sql`](sql/03-customers.sql)

The scripts create the database schema and insert the predefined products and customers.

### 3. Configure Java & Maven

1. Open the project directory in IntelliJ IDEA.
2. Import the project using `pom.xml`.
3. Set the Project SDK to JDK 21.
4. Reload Maven to download the required dependencies.

### 4. Configure JDBC Authentication

Download the native Windows authentication library:

[mssql-jdbc_auth-13.6.2.x64.dll](https://repo.maven.apache.org/maven2/com/microsoft/sqlserver/mssql-jdbc_auth/13.6.2.x64/mssql-jdbc_auth-13.6.2.x64.dll)

Place the DLL in:

```text
C:\sqljdbc-auth
```

Configure the following VM option for both `Main` and `ApiServer`:

```text
-Djava.library.path=C:\sqljdbc-auth
```

The application uses Windows integrated authentication through the Microsoft JDBC Driver.

The connection configuration is defined in `ProductRepository.java`.

### 5. Start the Console Application

Navigate to:

[`Main.java`](src/main/java/org/example/Main.java)

Run the `main()` method and select a customer using their ID.

### 6. Start the Browser Shop & API

Navigate to:

[`ApiServer.java`](src/main/java/org/example/ApiServer.java)

Run the `main()` method.

Expected server output:

```text
API running at http://127.0.0.1:8080
Shop page: http://127.0.0.1:8080/shop
```

Open the browser shop:

[http://127.0.0.1:8080/shop](http://127.0.0.1:8080/shop)

Keep the API server running while performing API or browser automation tests.

---

## 🧪 Software Testing

The project combines multiple testing approaches to verify application behaviour at different levels.

### Testing Architecture

```mermaid
graph TD
    A["Software Testing"] --> B["JUnit Unit Testing"]
    A --> C["Postman API Testing"]
    A --> D["Selenium Browser Testing"]
    B --> E["Cart and Discount Logic"]
    C --> F["HTTP and JSON Responses"]
    D --> G["Browser and Checkout Workflows"]
    F --> H["SQL Server Persistence"]
    G --> H
```

### Testing Strategy

| Testing Type | Tool | Primary Scope |
|---|---|---|
| Unit Testing | JUnit Jupiter | Individual cart operations and business rules. |
| API Testing | Postman | HTTP methods, response data, validation, and checkout behaviour. |
| Browser Automation | Selenium WebDriver | Browser interactions and integrated application workflows. |
| Database Verification | SQL Server / SSMS | Stored records, inventory changes, and relational data consistency. |
| Manual Testing | Console, Browser, Postman | Functional behaviour and exploratory verification. |

Database verification through the application workflow is distinct from a dedicated automated database test suite.

---

## 🔬 JUnit Unit Testing

JUnit Jupiter is used to verify individual cart operations independently of the database and browser interface.

### Test Class

[`CartTest.java`](src/test/java/org/example/CartTest.java)

| Test ID | Test Method | Coverage |
|---|---|---|
| UT-01 | `calculatesTotalForTwoLaptopsAfterDiscount` | Discount calculation and cart total. |
| UT-02 | `rejectsQuantityGreaterThanStock` | Insufficient stock exception and unchanged empty cart. |

### Example Unit Test

```java
@Test
void calculatesTotalForTwoLaptopsAfterDiscount()
        throws InsufficientStockException {

    Cart cart = new Cart();

    Product laptop = new Electronics(
            1, "Laptop", 30000, 5, 12
    );

    cart.addProduct(laptop, 2);

    assertEquals(
            54000.0,
            cart.calculateTotal(),
            0.01
    );
}
```

### Negative Test Scenario

```java
@Test
void rejectsQuantityGreaterThanStock() {

    Cart cart = new Cart();

    Product laptop = new Electronics(
            1, "Laptop", 30000, 5, 12
    );

    assertThrows(
            InsufficientStockException.class,
            () -> cart.addProduct(laptop, 6)
    );

    assertTrue(cart.isEmpty());
}
```

### Run Unit Tests

```bash
mvn test -Dtest=CartTest
```

These tests do not require a running SQL Server instance or HTTP server.

---

## 📡 Postman API Testing

The project includes a Postman collection for verifying local API behaviour.

### Collection

[E-Commerce API.postman_collection.json](postman/E-Commerce%20API.postman_collection.json)

### Prepare Sample Order History

The original order history assertion expects order `1` to belong to customer `1` with a total of `54000.00`.

On a fresh test database, submit the following request once, before creating any other order:

```http
POST http://127.0.0.1:8080/checkout
Content-Type: application/json

{"customerId":1,"productId":1,"quantity":2}
```

If the expected order already exists, skip this request.

For the Selenium customer-history scenario, create order `2` for customer `2` immediately afterwards on a fresh database:

```http
POST http://127.0.0.1:8080/checkout
Content-Type: application/json

{"customerId":2,"productId":3,"quantity":1}
```

The remaining sample customers can receive demonstration orders using `productId` 3 and quantity 1 if required.

Do not assume that existing databases will generate the same order IDs. The original history tests depend on the expected fixture records.

### Original API Test Coverage

| Test ID | Scenario | Expected Behaviour |
|---|---|---|
| API-01 | Retrieve product catalogue. | Return successful product data and correct pricing. |
| API-02 | Send unsupported POST request to `/products`. | Return `405 Method Not Allowed`. |
| API-03 | Retrieve the prepared customer order history. | Return the expected order information. |
| API-04 | Retrieve orders without a customer ID. | Return `400 Bad Request`. |
| API-05 | Submit checkout with quantity zero. | Return `400 Bad Request`. |

### Run API Tests

1. Start `ApiServer`.
2. Open Postman Desktop.
3. Import the provided collection.
4. Prepare the required sample order records.
5. Open the Collection Runner.
6. Run the five original requests.
7. Review the test assertions and response results.

### Recorded API Test Results

| Metric | Recorded Result |
|---|---:|
| Requests Executed | 5 |
| Assertions Passed | 10 |
| Failures | 0 |
| Errors | 0 |

A separate successful checkout was also verified manually in Postman. The order appeared in the customer's history and inventory decreased by the purchased quantity.

These figures represent previously recorded test execution results.

---

## 🤖 Selenium Browser Automation

Selenium WebDriver is used with Google Chrome and JUnit Jupiter to automate browser interactions and verify integrated application behaviour.

### Test Classes

- [`ShopUiIT.java`](src/test/java/org/example/ShopUiIT.java)
- [`CheckoutUiIT.java`](src/test/java/org/example/CheckoutUiIT.java)

### Shop Interface Tests

| Test ID | Test Method | Coverage |
|---|---|---|
| UI-01 | `showsLaptopDiscountedPriceAfterLoadingProducts` | Correct discounted price displayed. |
| UI-02 | `loadsThreeProductsAfterClickingButton` | Product catalogue loading and expected product count. |
| UI-03 | `reloadingProductsDoesNotDuplicateRows` | Prevention of duplicate product rows after reloading. |
| UI-04 | `showsOrdersForTheSelectedCustomer` | Customer-specific order history and interface state changes. |

### Checkout Integration Tests

| Test ID | Test Method | Coverage |
|---|---|---|
| UI-05 | `placesOrderAndUpdatesHistoryAndStock` | Successful checkout, order history, and inventory reduction. |
| UI-06 | `rejectsOrderWhenQuantityExceedsStock` | Insufficient stock rejection and unchanged displayed inventory. |

### Automation Techniques

The browser tests demonstrate:

- WebDriver session management.
- Element location using IDs and CSS selectors.
- Button interaction.
- Form input handling.
- Dropdown selection.
- Explicit waits using `WebDriverWait`.
- Verification using JUnit assertions.
- Dynamic order identifier extraction.
- Browser cleanup using `driver.quit()`.

### Successful Checkout Verification

The checkout integration test:

1. Loads the product catalogue.
2. Records the current T-Shirt stock.
3. Selects customer Ahmed.
4. Purchases one T-Shirt.
5. Verifies the checkout confirmation.
6. Extracts the generated order number.
7. Loads the customer's order history.
8. Verifies that the new order appears.
9. Reloads the product catalogue.
10. Verifies that stock decreases by one.

### Insufficient Stock Verification

The rejection test submits a quantity greater than the available stock.

It verifies that:

- The `Insufficient stock` message is displayed.
- The displayed inventory remains unchanged.

### Run Browser Automation Tests

With Chrome installed and the API server running:

```bash
mvn test -Dtest=ShopUiIT,CheckoutUiIT
```

The test database must contain the expected three sample products and the required customer order fixtures.

At least one T-Shirt must remain in stock.

Each successful checkout test creates a persistent test order and consumes one T-Shirt.

---

## 📊 Recorded Testing Results

### Combined Maven Test Execution

```bash
mvn test -Dtest=CartTest,ShopUiIT,CheckoutUiIT
```

| Test Class | Tests | Recorded Status |
|---|---:|---|
| CartTest | 2 | Passed |
| ShopUiIT | 4 | Passed |
| CheckoutUiIT | 2 | Passed |
| **Total** | **8** | **Passed** |

| Execution Metric | Recorded Result |
|---|---:|
| Tests Executed | 8 |
| Tests Passed | 8 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Pass Rate | 100% |

### Recorded Checkout Evidence

| Verification | Recorded Result |
|---|---|
| Customer | Ahmed |
| Order ID | 1003 |
| Product | T-Shirt |
| Quantity | 1 |
| Order Total | 425.00 |
| Order Status | PENDING |
| Stock Before Checkout | 16 |
| Stock After Checkout | 15 |

After updating Selenium WebDriver to version `4.54.0`, all four `ShopUiIT` tests were also recorded as passing without the previous Chrome 158 CDP warning.

### Testing Summary

| Testing Area | Recorded Execution |
|---|---|
| Java Unit Tests | 2 passed |
| Selenium Browser Tests | 6 passed |
| Postman Collection | 5 requests |
| Postman Assertions | 10 passed |

The recorded pass rates apply only to the executed test cases. They do not represent complete application coverage or proof that the system is defect-free.

---

## 📝 Additional Suggested Test Scenarios

The following scenarios represent opportunities to expand the existing test coverage.

| Test ID | Scenario | Expected Result |
|---|---|---|
| EXT-01 | Checkout with an empty console cart. | Checkout rejected without creating an order. |
| EXT-02 | Add the same product multiple times within stock. | Existing cart quantity increases correctly. |
| EXT-03 | Update quantity beyond available stock. | Update rejected and existing quantity preserved. |
| EXT-04 | Remove an unknown cart product. | Product-not-found exception handled. |
| EXT-05 | Checkout with an unknown customer ID. | HTTP `404` returned. |
| EXT-06 | Checkout with an unknown product ID. | HTTP `404` returned. |
| EXT-07 | Submit malformed JSON. | HTTP `400` returned. |
| EXT-08 | Submit an oversized checkout request. | HTTP `413` returned. |
| EXT-09 | Perform a valid order status transition. | New status saved successfully. |
| EXT-10 | Attempt an invalid order status transition. | Operation rejected and status unchanged. |
| EXT-11 | Retrieve orders after restarting the application. | Previously saved orders remain available. |
| EXT-12 | Trigger a database failure during checkout. | Transaction rolls back without partial order data. |
| EXT-13 | Submit competing checkout requests for limited stock. | Inventory remains non-negative. |
| EXT-14 | Cancel a pending order. | Order status changes to CANCELLED. |
| EXT-15 | Attempt to modify a delivered order's status. | Invalid transition rejected. |

These are proposed additional test scenarios, not recorded test execution results.

---

## 📋 Project Scope

This project demonstrates the integration of Java development, object-oriented modelling, relational database persistence, local HTTP APIs, browser interaction, and software testing.

It is designed as an educational graduation project rather than a production-ready commercial e-commerce platform.

### Current Limitations

- Customer selection does not provide authentication or authorisation.
- The browser checkout supports one product type per request.
- The API runs locally on `127.0.0.1`.
- No payment gateway or payment transaction table is implemented.
- Order cancellation does not automatically restore product stock.
- No refund or return management workflow is implemented.
- Order status management is available through the console only.
- Product administration is not exposed through the current interfaces.
- The console product catalogue is initially loaded into memory and may not reflect inventory changes made by another application session until reloaded through a new session.
- Some database-level checkout conflicts are returned as generic server errors.
- Monetary calculations use Java `double`, although SQL Server stores monetary values using decimal columns.
- Database connection settings are currently defined in the application source code.
- The local database configuration trusts the server certificate.
- Some tests depend on predefined customer records and specific order IDs.
- Browser checkout tests modify the test database.
- Automated coverage is limited to the currently implemented test cases.
- No dedicated automated database test suite, coverage report, or CI/CD pipeline is included.

---

## 🚀 Future Improvements

- [x] Implement object-oriented product models.
- [x] Implement product-specific discount calculations.
- [x] Implement console shopping cart management.
- [x] Integrate SQL Server using JDBC.
- [x] Persist customer orders and order items.
- [x] Implement transactional checkout.
- [x] Implement order lifecycle validation.
- [x] Implement a local HTTP API.
- [x] Implement a browser-based shopping interface.
- [x] Implement JUnit unit tests.
- [x] Implement Postman API tests.
- [x] Implement Selenium browser automation.
- [ ] Implement customer authentication and authorisation.
- [ ] Implement browser-based multi-product carts.
- [ ] Introduce payment management.
- [ ] Implement cancellation-related stock restoration.
- [ ] Introduce dedicated administrative operations.
- [ ] Improve API error classification.
- [ ] Use `BigDecimal` consistently for monetary calculations.
- [ ] Externalise database connection configuration.
- [ ] Improve test data isolation and cleanup.
- [ ] Expand automated test coverage.
- [ ] Implement dedicated database integration tests.
- [ ] Generate automated test reports.
- [ ] Introduce GitHub Actions for continuous integration.

---

## 🎯 Learning Objectives

### Software Development

- Apply Java fundamentals and Object-Oriented Programming.
- Design interconnected domain models.
- Implement inheritance, abstraction, and polymorphism.
- Apply encapsulation and custom exception handling.
- Manage collections and application state.
- Implement e-commerce business rules.

### Database & Backend Development

- Design relational database schemas.
- Implement primary keys, foreign keys, and data constraints.
- Connect Java applications to SQL Server using JDBC.
- Execute parameterised SQL statements.
- Implement transactional operations and rollback behaviour.
- Develop HTTP endpoints using Java HttpServer.
- Process JSON requests and responses using Jackson.

### Software Testing & Quality Assurance

- Understand different software testing levels.
- Design positive, negative, and boundary test scenarios.
- Implement Java unit tests using JUnit.
- Validate API behaviour using Postman.
- Automate browser interactions using Selenium WebDriver.
- Verify checkout, inventory, and order persistence.
- Analyse test results and identify coverage limitations.
- Understand the importance of test data preparation and repeatability.

### Development Tools

- Manage Java dependencies and builds using Maven.
- Develop and debug applications using IntelliJ IDEA.
- Manage SQL Server databases using SSMS.
- Use Git and GitHub for source control.
- Create professional technical project documentation.

---

## 📖 Technical References

- [Java 21 Documentation](https://docs.oracle.com/en/java/javase/21/)
- [Java HttpServer Documentation](https://docs.oracle.com/en/java/javase/21/docs/api/jdk.httpserver/com/sun/net/httpserver/HttpServer.html)
- [Apache Maven Documentation](https://maven.apache.org/guides/)
- [Microsoft JDBC Driver Documentation](https://learn.microsoft.com/en-us/sql/connect/jdbc/microsoft-jdbc-driver-for-sql-server)
- [Microsoft JDBC Windows Authentication](https://learn.microsoft.com/en-us/sql/connect/jdbc/building-the-connection-url#connecting-with-integrated-authentication-on-windows)
- [SQL Server Documentation](https://learn.microsoft.com/en-us/sql/)
- [Jackson Documentation](https://github.com/FasterXML/jackson-databind)
- [JUnit 5 User Guide](https://docs.junit.org/5.13.4/user-guide/)
- [Postman Collection Runner Documentation](https://learning.postman.com/docs/tests-and-scripts/running-collections/intro-to-collection-runs)
- [Selenium WebDriver Documentation](https://www.selenium.dev/documentation/webdriver/)

---


## 👥 Team Members

**Digital Egypt Pioneers Initiative (DEPI)**

Software Testing — Graduation Project

| Team Member | GitHub Profile |
|---|---|
| **Ahmed Gaber Abdeldayem Abdullah** | [![GitHub](https://img.shields.io/badge/SymbianDevAhmed-181717?style=flat-square&logo=github&logoColor=white)](https://github.com/SymbianDevAhmed) |
| **Amr Gamal Elsayed Abdelaziz** | [![GitHub](https://img.shields.io/badge/AmrGamall-181717?style=flat-square&logo=github&logoColor=white)](https://github.com/AmrGamall) |
| **Nada Yasser Mahmoud Mohammed** | [![GitHub](https://img.shields.io/badge/Nadayasser1-181717?style=flat-square&logo=github&logoColor=white)](https://github.com/Nadayasser1) |
| **Makarious Zaytoun Shawky Wahba** | — |
| **Berta Emil Iskandar Sedhom** | — |
