# 🚀 Swag Labs Automation Testing Framework

**DEPI (Digital Egypt Pioneers Initiative) — Software Testing Track • Group ALX5_SWD6_G1 • Instructor: Ahmed Halim**

![DEPI UI Testing Infographic — one-page visual overview of the Swag Labs UI testing process](DEPI_UI_Testing_Infographic.png)

## 📖 Overview

This project is an **End-to-End UI Automation Testing Framework** built for the [Swag Labs Demo Application (SauceDemo)](https://www.saucedemo.com/).

The framework follows automation testing best practices and uses the **Page Object Model (POM)** design pattern to ensure maintainability, scalability, and reusability — covering the **Login, Inventory, Cart, and Checkout** shopper journeys with **Java 26 / Selenium WebDriver / TestNG / Maven**.

📊 **Manual testing baseline:** 261 manual test cases executed (180 Passed / 75 Failed / 6 Blocked) and 59 logged defects — all documented in `Swag Labs Manual test cases & Bug reports.xlsx` (also kept under `Source code/manual-testing/`). 🔗 Requirements, user stories, and defect links are maintained in `requirements-gathering.pdf` and the workbook.

## 🔧 Technologies Used

| Technology | Version |
|---|---|
| ☕ Java | 26 |
| 🌐 Selenium WebDriver | 4.51.0 |
| 🧪 TestNG | 7.12.0 |
| 📦 Maven | Latest |
| 📊 Allure Reporting (`allure-testng`) | 2.35.3 |
| 🚗 ChromeDriver provisioning | Selenium Manager (built into Selenium 4.51) |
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
├── manual-testing/
│   └── 📄 Swag Labs Manual test cases & Bug reports.xlsx
├── pom.xml
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── 📄 BasePage.java             # Shared page behaviour + explicit waits
│   │       ├── 📄 LoginPage.java
│   │       ├── 📄 InventoryPage.java
│   │       ├── 📄 CartPage.java
│   │       ├── 📄 CheckoutPage.java
│   │       └── utils/
│   │           ├── 📄 ConfigReader.java     # Reads config.properties
│   │           ├── 📄 DriverFactory.java    # Chrome options + driver creation
│   │           ├── 📄 GeneralAssertions.java# Reusable assertion helpers
│   │           ├── 📄 WaitUtils.java        # Reusable explicit-wait helpers
│   │           ├── 📄 ScreenshotUtils.java  # Failure screenshot capture
│   │           └── 📄 TestConstants.java    # Shared constants / expected values
│   └── test/
│       ├── java/
│       │   ├── 📄 BaseTest.java             # Driver lifecycle, page wiring, login helpers
│       │   ├── 📄 LoggedInBaseTest.java     # Logs in before each test (Inventory/Cart/Checkout)
│       │   ├── 📄 LoginTest.java
│       │   ├── 📄 InventoryTest.java
│       │   ├── 📄 CartTest.java
│       │   ├── 📄 CheckoutTest.java
│       │   └── dataProviders/
│       │       ├── 📄 LoginDataProvider.java
│       │       └── 📄 InventoryDataProvider.java
│       └── resources/
│           └── 📄 config.properties         # Base URL + demo accounts
```

**Base classes:** `BaseTest` owns the WebDriver lifecycle (create via `DriverFactory`, screenshot on failure, quit) and wires the page objects; `LoggedInBaseTest` extends it and signs in with the valid demo user before every test, so module tests start from an authenticated session.

## 🧰 Utilities

### 🚗 DriverFactory

Creates the Chrome driver with password-manager/leak-detection suppression options and a maximized window; driver binary resolution is handled by Selenium Manager.

### ⏳ WaitUtils

Reusable explicit-wait methods:

- `waitForVisibility()`
- `waitForVisibilityQuickly()`
- `waitForClickable()`
- `waitForPresence()`

### 🧮 GeneralAssertions

Reusable assertion helpers: URL equality/containment checks, amount comparison with a tolerance delta, and sorted-order verification for product lists.

### 📸 ScreenshotUtils

Captures screenshots on failure for debugging and reporting.

### ⚙️ ConfigReader

Reads application configuration from `config.properties` (base URL and demo accounts, including the locked-out user).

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

Prerequisites: **JDK 26**, **Maven 3.9+**, **Google Chrome** (ChromeDriver is resolved automatically by Selenium Manager).

```bash
cd "Source code"

# Run all tests (every *Test class via the Surefire TestNG provider)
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
| System analysis & design | `System Analysis & Design.pdf` |
| Test Plan | `Test Plan - Swag Labs Automation Framework.pdf` |
| Manual test cases & bug reports workbook | `Swag Labs Manual test cases & Bug reports.xlsx` |
| Test Summary Report | `Swag Labs Test Summary Report.pdf` |
| Infographic | `DEPI_UI_Testing_Infographic.png` / `.pptx` |
| Automation framework | `Source code/` |
