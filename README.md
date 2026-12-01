# Swag Labs — UI Test Automation Framework

**DEPI Software Testing Track • Group ALX5_SWD6_G1 • Instructor: Ahmed Halim**

![DEPI UI Testing Infographic — one-page visual overview of the Swag Labs UI testing process](DEPI_UI_Testing_Infographic.png)

## Overview

End-to-end UI automation of the public demo store [Swag Labs (saucedemo.com)](https://www.saucedemo.com/) using **Selenium WebDriver + Java + TestNG + Maven**, following the **Page Object Model (POM)** with **Allure** reporting.

| Area | Test class | `@Test` methods |
|---|---|---|
| Login | `LoginTest` | 9 |
| Inventory | `InventoryTest` | 24 |
| Cart | `CartTest` | 4 |
| Checkout | `CheckoutTest` | 3 |
| **Total** | | **40** (50 invocations via `@DataProvider`) |

The manual suite (261 test cases) and the 59 logged defects are documented in `Swag Labs Manual test cases & Bug reports.xlsx`.

## Tech Stack

**Java 25+** • **Selenium WebDriver 4.54.0** • **TestNG 7.12.0** • **Maven** • **Allure 2.35.3** • **WebDriverManager 6.4.1** (auto ChromeDriver) • **Google Chrome**

## Quick Start

Requires: JDK 25+, Maven 3.9+, Chrome.

```bash
cd "Source code"

mvn clean test                # run the full suite defined in testng.xml
mvn -Dtest=CheckoutTest test  # run a single test class
mvn allure:serve              # generate and open the Allure report
```

Configuration (URL, demo accounts, browser) lives in `src/test/resources/config.properties`.

## Project Structure

```
Source code/
├── src/main/java/pages/          # BasePage + Login / Inventory / Cart / Checkout page objects
├── src/main/java/utils/          # ConfigReader, ScreenshotUtils, TestConstants, WaitUtils
├── src/test/java/                # BaseTest + test classes + dataProviders
├── src/test/resources/           # config.properties + testng.xml
└── screenshots/                  # failure evidence
```

## Team

| Member | Area |
|---|---|
| Omnia Ahmed Mohamed (Team Leader) | Coordination, framework, reporting, Inventory |
| Mohamed Ali Abdelrahman | Login |
| Eman Abd Elhady Hassan | Cart |
| Reham Hesham Roshdy Mohamed | Inventory — footer & side menu |
| Mai Ramadan Mahmoud Ahmed | Checkout |

## Deliverables

Project proposal • Test Plan • Manual test cases & bug reports workbook • Requirements gathering•  System Analysis & Design • Test Summary Report • Presentation • Infographic (`DEPI_UI_Testing_Infographic.png`)
