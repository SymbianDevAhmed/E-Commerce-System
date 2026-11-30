# 🛒 E-Commerce System – Java

<p align="center">
  A Java e-commerce application with a console interface, a browser-based shop, a local JSON API, and SQL Server persistence.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 21"/>
  <img src="https://img.shields.io/badge/Maven-Build_Tool-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven"/>
  <img src="https://img.shields.io/badge/SQL_Server-Database-CC2927?style=for-the-badge" alt="SQL Server"/>
  <img src="https://img.shields.io/badge/OOP-Object--Oriented_Programming-3776AB?style=for-the-badge" alt="OOP"/>
</p>

---

## 📌 About the Project

The **E-Commerce System** is a diploma project developed to practise Java, Object-Oriented Programming (OOP), database integration, and software testing.

The console application supports cart management, checkout, and order status updates. The browser shop lets users browse products, place an order for a selected customer, and look up that customer's order history. SQL Server stores customers, products, orders, and order items.

---

## ✨ Key Features

- 👤 **Customer Selection** — Select a sample customer to place an order or view their order history.
- 📦 **Product Catalogue** — Browse electronics and clothing, including discounted prices and available stock.
- 🛒 **Shopping Cart** — Add or remove products, change quantities, and view the cart total in the console.
- 💰 **Product Discounts** — Calculate final prices using the discount rules for each product type.
- 🧾 **Checkout** — Save the order and its line items and update stock in one SQL Server transaction.
- 📋 **Order History** — Retrieve saved customer orders after restarting the application.
- 🚚 **Order Status Management** — Confirm, ship, deliver, or cancel orders from the console according to the allowed status transitions.
- 🌐 **Browser Shop and Local API** — Browse products, view orders, and purchase one product type per checkout request.
- 🧪 **Software Testing** — Run JUnit tests for cart logic, Postman checks for the API, and Selenium tests for the browser workflow.

---

## 🧠 OOP Concepts Applied

| Concept | Description |
|---|---|
| **Encapsulation** | Keep product, cart, customer, and order data inside their respective classes. |
| **Inheritance** | Extend the abstract `Product` class with `Electronics` and `Clothing`. |
| **Abstraction** | Define common product behaviour in `Product`. |
| **Polymorphism** | Apply each product type’s own discount calculation. |
| **Enum** | Model the order lifecycle with `OrderStatus` and enforce valid state transitions in `Order`. |

---

## 🛠️ Technologies & Tools

<p align="center">
  <img src="https://img.shields.io/badge/IntelliJ_IDEA-IDE-000000?style=for-the-badge&logo=intellijidea&logoColor=white" alt="IntelliJ IDEA"/>
  <img src="https://img.shields.io/badge/JDBC-Database_Access-1F4E78?style=for-the-badge" alt="JDBC"/>
  <img src="https://img.shields.io/badge/Jackson-JSON-3776AB?style=for-the-badge" alt="Jackson"/>
  <img src="https://img.shields.io/badge/JUnit_5-Unit_Tests-25A162?style=for-the-badge&logo=junit5&logoColor=white" alt="JUnit 5"/>
  <img src="https://img.shields.io/badge/Postman-API_Testing-FF6C37?style=for-the-badge&logo=postman&logoColor=white" alt="Postman"/>
  <img src="https://img.shields.io/badge/Selenium-Browser_Testing-43B02A?style=for-the-badge&logo=selenium&logoColor=white" alt="Selenium"/>
  <img src="https://img.shields.io/badge/GitHub-Repository-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub"/>
</p>

The application uses Java 21, Maven, the Microsoft JDBC Driver for SQL Server, Java’s built-in `HttpServer`, and Jackson. Browser tests use Selenium WebDriver 4.54.0 with Google Chrome.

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
│   └── test/java/org/example/
│       ├── CartTest.java
│       ├── ShopUiIT.java
│       └── CheckoutUiIT.java
├── pom.xml
└── README.md
```

---

## ▶️ How to Run

### Prerequisites

- Windows with 64-bit JDK 21 and IntelliJ IDEA
- SQL Server running locally with TCP/IP enabled on port `1433`
- SQL Server Management Studio (SSMS)
- Maven or IntelliJ IDEA’s bundled Maven
- Google Chrome for browser testing
- Postman Desktop for API testing

### 1. Set up SQL Server

In SSMS, connect to `tcp:localhost,1433` using **Windows Authentication**. Run the scripts in the [`sql`](sql/) folder in this order.

1. [`00-create-database.sql`](sql/00-create-database.sql)
2. [`01-products.sql`](sql/01-products.sql)
3. [`02-orders.sql`](sql/02-orders.sql)
4. [`03-customers.sql`](sql/03-customers.sql)

The scripts create the `ECommerceSystem` database and its four tables (`Products`, `Customers`, `Orders`, and `OrderItems`). They also add the sample products and these five customers.

| Customer ID | Customer |
|---:|---|
| `1` | Ahmed |
| `2` | Nada |
| `3` | Amr |
| `4` | Makarious |
| `5` | Berta |

### 2. Configure Java and JDBC

1. Clone or download the repository and open it as a Maven project in IntelliJ IDEA.
2. Set the Project SDK to **JDK 21** and reload Maven.
3. Download [mssql-jdbc_auth-13.6.2.x64.dll](https://repo.maven.apache.org/maven2/com/microsoft/sqlserver/mssql-jdbc_auth/13.6.2.x64/mssql-jdbc_auth-13.6.2.x64.dll) and place it in `C:\sqljdbc-auth`.
4. Add this VM option to the run configurations for both `Main` and `ApiServer`.

```text
-Djava.library.path=C:\sqljdbc-auth
```

[Microsoft JDBC documentation for Windows Authentication](https://learn.microsoft.com/en-us/sql/connect/jdbc/building-the-connection-url#connecting-with-integrated-authentication-on-windows)

### 3. Start the application

- **Console:** Run `org.example.Main` and select a customer by ID.
- **Browser shop:** Run `org.example.ApiServer`, then open [http://127.0.0.1:8080/shop](http://127.0.0.1:8080/shop). Use **Load products** to view prices and stock. Select a customer and use **Load orders** to view their history.
- **API and tests:** Keep `ApiServer` running while sending Postman requests or running the Selenium tests.

---

## 🌐 API Endpoints

| Method | Endpoint | What it does | Success response |
|---|---|---|---|
| `GET` | `/shop` | Opens the browser shop. | `200 OK` |
| `GET` | `/products` | Returns products with original prices, discounted prices, and stock. | `200 OK` |
| `GET` | `/orders?customerId=1` | Returns the order history for the supplied customer ID. | `200 OK` |
| `POST` | `/checkout` | Creates an order for one product type and reduces its stock by the quantity purchased. | `201 Created` |

The server binds to `127.0.0.1:8080` for local demonstrations with sample customers.

---

## 🧪 Testing

### JUnit unit tests

Run this command from the project root.

```bash
mvn test -Dtest=CartTest
```

`CartTest` checks the discounted total for two laptops and verifies that adding a quantity above available stock leaves the cart empty.

### Prepare sample order history

The original Postman history check expects order `1` to belong to Ahmed (`customerId` `1`) and have a total of `54000.00`. On a fresh test database, send this request **once, before creating any other order**. If the expected order already exists, skip this request.

```http
POST http://127.0.0.1:8080/checkout
Content-Type: application/json

{"customerId":1,"productId":1,"quantity":2}
```

To demonstrate order history for the rest of the team, use the same endpoint with `productId` `3` (T-Shirt) and `quantity` `1`. Send one request for each of the remaining customers whose history is empty. The customer IDs are `2`, `3`, `4`, and `5`.

### Postman API tests

1. Start `ApiServer` and import the [E-Commerce API collection](postman/E-Commerce%20API.postman_collection.json) into Postman Desktop.
2. Prepare the sample order above if you are using a fresh database.
3. Run the five original checks in the collection. They cover product data and pricing, unsupported `POST /products`, customer order history, a missing customer ID, and checkout with a quantity of zero.

**Recorded result:** 5 requests, 10 passed assertions, 0 failures, and 0 errors.

A successful checkout was also verified manually in Postman. The new order appeared in the customer's history and stock decreased by the quantity purchased.

[Postman Collection Runner documentation](https://learning.postman.com/docs/tests-and-scripts/running-collections/intro-to-collection-runs)

### Selenium browser tests

With Chrome installed and `ApiServer` running, use this command from the project root. In IntelliJ IDEA, you can enter the same command under **Maven → Execute Maven Goal**.

```bash
mvn test -Dtest=CartTest,ShopUiIT,CheckoutUiIT
```

| Test class | Tests | Coverage |
|---|---:|---|
| `CartTest` | 2 | Cart totals and stock validation |
| `ShopUiIT` | 4 | Browser shop, product catalogue, and order history |
| `CheckoutUiIT` | 2 | Successful purchase and rejection when the requested quantity exceeds stock |

The successful checkout test buys one T-Shirt for Ahmed, reads the order number from the confirmation, checks that the same number appears in his history, and verifies that stock decreases by one. The rejection test checks for the `Insufficient stock` message and verifies that stock stays unchanged.

Use a test database with at least one T-Shirt in stock. Each full run creates one test order and consumes one T-Shirt.

**Recorded results**

- Combined Maven run — **8 passed**, 0 failures, 0 errors, 0 skipped.
- Checkout verification — order `#1003` appeared in Ahmed’s history with status `PENDING` and a total of `425.00`. T-Shirt stock went from `16` to `15`.
- After updating Selenium to `4.54.0`, all **4 `ShopUiIT` tests** passed without the Chrome 158 CDP warning.

[Selenium WebDriver documentation](https://www.selenium.dev/documentation/webdriver/getting_started/)

---

## 🎯 Learning Objectives

- Apply Java fundamentals and Object-Oriented Programming to a shopping workflow.
- Model customers, products, and orders in a relational database.
- Use JDBC and SQL transactions to keep orders and inventory consistent.
- Build a local HTTP API and return JSON responses.
- Test cart logic with JUnit, API behaviour with Postman, and browser workflows with Selenium.
- Validate stock limits, checkout, and order status transitions.

---

## 👥 Team Members

- Ahmed Gaber Abdeldayem Abdullah
- Amr Gamal Elsayed Abdelaziz
- Nada Yasser Mahmoud Mohammed
- Makarious Zaytoun Shawky Wahba
- Berta Emil Iskandar Sedhom
