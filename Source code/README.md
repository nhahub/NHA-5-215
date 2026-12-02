🚀 Swag Labs Automation Testing Framework

📖 Overview

This project is an End-to-End UI Automation Testing Framework built for the Swag Labs Demo Application.

The framework follows automation testing best practices and uses the Page Object Model (POM) design pattern to ensure maintainability, scalability, and reusability.

🔧 Technologies Used

☕ Java

🌐 Selenium WebDriver

🧪 TestNG

📦 Maven

📊 Allure Reporting

📑 Data Providers

⏳ Explicit Waits

✨ Project Features

🔐 Login Module

✅ Successful Login

✅ Invalid Login Validation

✅ Empty Credentials Validation

✅ Locked User Validation

✅ Error Message Verification

📦 Inventory Module

✅ Products Display Verification

✅ Products Count Validation

✅ Product Sorting Validation

✅ Product Details Navigation

✅ Add Product To Cart

✅ Remove Product From Cart

✅ Cart Badge Validation

✅ Sidebar Navigation

✅ Footer Validation

✅ Multi-User Validation

🛒 Cart Module

✅ Add Product To Cart

✅ Remove Product From Cart

✅ Continue Shopping

✅ Checkout Navigation

✅ Cart Persistence Validation

💳 Checkout Module

✅ Checkout Overview Validation

✅ Customer Information Validation

✅ Required Fields Validation

✅ Successful Checkout Flow

✅ Order Completion Validation

🏗️ Project Structure

📁 src
 
│
 
├── 📁 main
 
│
 
│ └── 📁 java
 
│
 
│ ├── 📄 BasePage.java
 
│
 
│ ├── 📄 LoginPage.java
 
│
 
│ ├── 📄 InventoryPage.java
 
│
 
│ ├── 📄 CartPage.java
 
│
 
│ ├── 📄 CheckoutPage.java
 
│
 
│ └── 📁 utils
 
│
 
│ ├── 📄 ConfigReader.java
 
│
 
│ ├── 📄 WaitUtils.java
 
│
 
│ ├── 📄 ScreenshotUtils.java
 
│
 
│ └── 📄 TestConstants.java
 
│
 
├── 📁 test
 
│
 
│ └── 📁 java
 
│
 
│ ├── 📄 BaseTest.java
 
│
 
│ ├── 📄 LoginTest.java
 
│
 
│ ├── 📄 InventoryTest.java
 
│
 
│ ├── 📄 CartTest.java
 
│
 
│ ├── 📄 CheckoutTest.java
 
│
 
│ └── 📁 dataProviders
 
│
 
│ ├── 📄 LoginDataProvider.java
 
│
 
│ └── 📄 InventoryDataProvider.java
 
│
 
└── 📁 resources
 
│
 
├── 📄 config.properties
 
│
 
└── 📄 testng.xml

Benefits

✅ Better Maintainability

✅ Better Readability

✅ Reusable Components

✅ Reduced Code Duplication

✅ Easier Test Maintenance

🧰 Utilities

⏳ WaitUtils

Reusable Explicit Wait methods:

waitForVisibility()

waitForClickable()

waitForUrlContains()

📸 ScreenshotUtils

Used to capture screenshots for debugging and reporting.

⚙️ ConfigReader

Reads application configuration from:

config.properties

📋 TestConstants

Stores reusable test data and expected values.

📊 Reporting

📈 Allure Reports

Generate Allure Report:

allure serve allure-results

Generate Static Report:

allure generate allure-results --clean -o allure-report

▶️ Running Tests

Run all tests:

mvn clean test

Run test suite:

testng.xml

🧪 Covered Test Scenarios

🔐 Login Testing

Successful Login

Invalid Login

Empty Username

Empty Password

Locked User Login

📦 Inventory Testing

Product Listing

Product Sorting

Product Details Navigation

Cart Badge Validation

Sidebar Functionality

Footer Validation

🛒 Cart Testing

Add Product

Remove Product

Continue Shopping

Checkout Navigation

Cart Persistence

💳 Checkout Testing

Checkout Overview Validation

Customer Information Validation

Required Field Validation

Order Completion Validation

📸 Screenshots

📊 Allure Report

Add Allure Report Screenshot Here

✅ Test Execution

Add Test Execution Screenshot Here

🛠️ Technologies

Technology	Version

Java	21+

Selenium WebDriver	4.x

TestNG	7.x

Maven	Latest

Allure	Latest

👥 Team Members

👨‍💻 Mohamed Ali 

👨‍💻 Omnia Ahmed

👨‍💻 Eman Abd elhady

👨‍💻 Reham Hesham

👨‍💻 Mai Ramadan
