# 🚀 Swag Labs Automation Testing Framework

**DEPI (Digital Egypt Pioneers Initiative) — Software Testing Track • Group ALX5_SWD6_G1 • Instructor: Ahmed Halim**

![DEPI UI Testing Infographic — one-page visual overview of the Swag Labs UI testing process](DEPI_UI_Testing_Infographic.png)

## 📖 Overview

This project is an **End-to-End UI Automation Testing Framework** built for the [Swag Labs Demo Application (SauceDemo)](https://www.saucedemo.com/).

The framework follows automation testing best practices and uses the **Page Object Model (POM)** design pattern to ensure maintainability, scalability, and reusability — covering the **Login, Inventory, Cart, and Checkout** shopper journeys with **Java 25+ / Selenium WebDriver / TestNG / Maven**.

📊 **Manual testing baseline:** 261 manual test cases executed (180 Passed / 75 Failed / 6 Blocked) and 59 logged defects — all documented in `Swag Labs Manual test cases & Bug reports.xlsx`. 🔗 Full traceability (requirements → user stories → cases → defects → automation) is provided in `RTM_ALX5_SWD6_G1`.

## 🔧 Technologies Used

| Technology | Version |
|---|---|
| ☕ Java | 25+ |
| 🌐 Selenium WebDriver | 4.54.0 |
| 🧪 TestNG | 7.12.0 |
| 📦 Maven | Latest |
| 📊 Allure Reporting (`allure-testng`) | 2.35.3 |
| 🔄 WebDriverManager (auto ChromeDriver) | 6.4.1 |
| 🌐 Google Chrome | Latest stable |

## 🧪 Covered Test Scenarios

### 🔐 Login Module

- ✅ Successful Login
- ✅ Invalid Login Validation
- ✅ Empty Credentials Validation
- ✅ Locked User Validation
- ✅ Error Message Verification

### 📦 Inventory Module

- ✅ Products Display Verification
- ✅ Products Count Validation
- ✅ Product Sorting Validation
- ✅ Product Details Navigation
- ✅ Add Product To Cart
- ✅ Remove Product From Cart
- ✅ Cart Badge Validation
- ✅ Sidebar Navigation
- ✅ Footer Validation
- ✅ Multi-User Validation

### 🛒 Cart Module

- ✅ Add Product To Cart
- ✅ Remove Product To Cart
- ✅ Continue Shopping
- ✅ Checkout Navigation
- ✅ Cart Persistence Validation

### 💳 Checkout Module

- ✅ Checkout Overview Validation
- ✅ Customer Information Validation
- ✅ Required Fields Validation
- ✅ Successful Checkout Flow
- ✅ Order Completion Validation

> The detailed manual test cases and their outcomes live in the workbook — this README never duplicates individual case identifiers.

## ✨ Framework Benefits

- ✅ Better Maintainability
- ✅ Better Readability
- ✅ Reusable Components
- ✅ Reduced Code Duplication
- ✅ Easier Test Maintenance

## 🏗️ Project Structure

```
Source code/
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── pages/
│   │       │   ├── 📄 BasePage.java          # Shared page behaviour + explicit waits
│   │       │   ├── 📄 LoginPage.java
│   │       │   ├── 📄 InventoryPage.java
│   │       │   ├── 📄 CartPage.java
│   │       │   └── 📄 CheckoutPage.java
│   │       └── utils/
│   │           ├── 📄 ConfigReader.java      # Reads config.properties
│   │           ├── 📄 WaitUtils.java         # Reusable explicit-wait helpers
│   │           ├── 📄 ScreenshotUtils.java   # Failure screenshot capture
│   │           └── 📄 TestConstants.java     # Shared constants / expected values
│   ├── test/
│   │   ├── java/
│   │   │   ├── 📄 BaseTest.java             # Driver setup/teardown, listeners
│   │   │   ├── 📄 LoginTest.java
│   │   │   ├── 📄 InventoryTest.java
│   │   │   ├── 📄 CartTest.java
│   │   │   ├── 📄 CheckoutTest.java
│   │   │   └── dataProviders/
│   │   │       ├── 📄 LoginDataProvider.java
│   │   │       └── 📄 InventoryDataProvider.java
│   │   └── resources/
│   │       ├── 📄 config.properties         # Base URL, credentials, browser
│   │       └── 📄 testng.xml                # Suite definition
│   └── screenshots/                         # Captured failure evidence
```

## 🧰 Utilities

### ⏳ WaitUtils

Reusable explicit-wait methods:

- `waitForVisibility()`
- `waitForClickable()`
- `waitForUrlContains()`

### 📸 ScreenshotUtils

Captures screenshots on failure for debugging and reporting.

### ⚙️ ConfigReader

Reads application configuration from `config.properties` (base URL, demo accounts, browser).

### 📋 TestConstants

Stores reusable test data and expected values.

## 📊 Reporting

Generate and open the Allure report:

```bash
allure serve allure-results
```

Generate a static report:

```bash
allure generate allure-results --clean -o allure-report
```

Maven Surefire output is also produced on every run as baseline evidence.

## ▶️ Running Tests

Prerequisites: **JDK 25+**, **Maven 3.9+**, **Google Chrome** (ChromeDriver is resolved automatically via WebDriverManager).

```bash
cd "Source code"

# Run all tests (suite defined in testng.xml)
mvn clean test

# Run a single test class
mvn -Dtest=CheckoutTest test

# Compile only — verifies the framework builds cleanly
mvn -q -DskipTests test-compile
```

## 👥 Team Members

| Member | Area |
|---|---|
| 👨‍💻 **Omnia Ahmed Mohamed** (Team Leader) | Coordination, framework, reporting, Inventory |
| 👨‍💻 **Mohamed Ali Abdelrahman** | Login |
| 👨‍💻 **Eman Abd Elhady Hassan** | Cart |
| 👨‍💻 **Reham Hesham Roshdy Mohamed** | Inventory — footer & side menu |
| 👨‍💻 **Mai Ramadan Mahmoud Ahmed** | Checkout |

## 📦 Deliverables

| Deliverable | File |
|---|---|
| Project proposal | `Project Proposal ALX5_SWD6_G1.pdf` |
| Requirements gathering | `requirements-gathering.pdf` |
| Requirements Traceability Matrix (RTM) | `RTM_ALX5_SWD6_G1.md` |
| System analysis & design | `System System Analysis & Design.pdf` |
| Test Plan | `Test Plan.pdf` |
| Manual test cases & bug reports workbook | `Swag Labs Manual test cases & Bug reports.xlsx` |
| Test Summary Report | `Test Summary Report.pdf` |
| Presentation | `Swag Labs QA Presentation ALX5_SWD6_G1.pptx` |
| Infographic | `DEPI_UI_Testing_Infographic.png` / `.pptx` |
| Automation framework | `Source code/` |
