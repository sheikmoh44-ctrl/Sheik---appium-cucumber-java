# Mobile Automation Framework - Java, Appium, Cucumber

This repository contains a mobile automation framework built using **Java**, **Appium**, and **Cucumber (BDD)**. The framework automates an **end-to-end purchase process** on an Android native application.

---

## Application Under Test
The automation is performed on the **Sauce Labs Sample Android App**, which includes verifying user login, product browsing, cart management, checkout, and order confirmation flows.

---

## Technologies Used
- Java (JDK 8)
- Appium
- Cucumber (Behavior Driven Development)
- Maven
- JUnit
- Physical Device or Cloud

---

## Project Structure
- **Page Object Model (POM)** for organizing app screens and interactions
- **Cucumber BDD** for defining clear and readable test scenarios
- **Hooks** for managing driver setup and teardown
- **Utilities** for configuration management (credentials, capabilities, etc.)
- **Externalized configuration** using a `config.properties` file to handle test data

---

## Automated Test Scenario
The test covers the following end-to-end user journey:
1. Launch the mobile app
2. Login with valid credentials
3. Validate the product catalog screen
4. Select a product
5. Add the product to the shopping cart
6. Navigates to the cart screen
7. Verify the product in the cart
8. Proceed to checkout
9. Fill in the required checkout details
10. Complete the purchase
11. Verify the order confirmation message

---

## How to Execute the Tests
1. Clone the repository:
2. Configure device and Appium details in `config.properties`
3. Start the Appium server
4. Execute tests using Maven:

### Reports
- Cucumber HTML report generated at: target/cucumber-report.html
