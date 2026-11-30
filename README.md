# Swag Labs — Automated UI Testing (DEPI · Group G1)

POM-based Selenium automation for the main shopper journeys on the Swag Labs (SauceDemo) store. No API testing, no live payments.

![Swag Labs UI Testing Infographic](./DEPI UI Testin هInfographic.png)

## At a glance

| Field | Value |
|---|---|
| **Target** | [https://www.saucedemo.com/v1/index.html](https://www.saucedemo.com/v1/index.html) (public testing site) |
| **Stack** | Java 25+ · Selenium WebDriver 4.54.0 · TestNG 7.12.0 · Maven · WebDriverManager 6.4.1 · POM · Allure 2.35.3 *(bonus)* |
| **Course** | DEPI — Software Testing Project, Group G1 |

## Scope — what we test

1. **Login** — valid credentials, locked-out user, invalid credentials
2. **Inventory** — browse, sort, details, add/remove, **incl. side menu & footer** (navigation, logout, reset, footer links & copyright)
3. **Cart** — separate page (review, remove, checkout entry)
4. **Checkout** — separate page (synthetic data, validation, overview & confirm)

Automation covers UI test types only: **Smoke, Functional UI, Regression, Data-Driven, Cross-User** (Selenium + TestNG, no Postman).

**Out of scope:** modifying the target site or its backend · live orders/payments · API testing · performance/security testing.

## Team — Group G1

| # | Name | Role |
|---:|---|---|
| 1 | Omnia Ahmed Mohamed | Team Leader — Inventory tester (products/sort) |
| 2 | Mohamed Ali Abdelrahman | Sub Leader — Login |
| 3 | Eman Abd Elhady Hassan | Member — Cart |
| 4 | Reham Hesham Roshdy Mohamed | Member — Inventory tester (footer links & copyright) |
| 5 | Mai Ramadan Mahmoud Ahmed | Member — Checkout |

## Test data (synthetic)

| Username | Password | Expected result |
|---|---|---|
| `standard_user` | `secret_sauce` | Successful login |
| `locked_out_user` | `secret_sauce` | Login blocked (error message) |
| `problem_user` | `secret_sauce` | Login succeeds (unusual UI behavior) |
| `performance_glitch_user` | `secret_sauce` | Login succeeds (slower page loads) |
| `invalid_user` | `secret_sauce` | Login blocked (invalid credentials) |

> All checkout data is synthetic, for academic purposes only. Behavior-variant users (problem/error/visual) are manual/known-bug coverage — automated asserts run on `standard_user` only.

## Run it

**Prerequisites:** Java 25+ (JDK 25) · Maven 3.8+ · Chrome · internet (ChromeDriver managed by WebDriverManager).

```text
src/
├── main/java/                      ← Page Objects
│   ├── BasePage.java
│   ├── LoginPage.java
│   ├── InventoryPage.java          ← incl. side menu & footer areas
│   ├── CartPage.java
│   └── utils/ (ConfigReader, ScreenshotUtils, TestConstants, WaitUtils)
└── test/
    ├── java/                       ← TestNG tests (37 methods / 46 executions with data providers)
    │   ├── BaseTest.java
    │   ├── LoginTest.java
    │   ├── InventoryTest.java
    │   ├── CartTest.java
    │   └── dataProviders/ (LoginDataProvider, InventoryDataProvider)
    └── resources/
        ├── config.properties
        └── testng.xml
```

```bash
cd "Swag Labs"          # the DepiAutomation project folder
mvn test                 # default suite (src/test/resources/testng.xml)
mvn test -Dheadless=true # headless (if configured)
mvn clean test           # clean run
```

Key dependencies (`DepiAutomation/pom.xml`): `selenium-java 4.54.0` · `testng 7.12.0` · `webdrivermanager 6.4.1` · `allure-testng 2.35.3` · `maven-surefire-plugin 3.5.4`.

## 4-week plan

| Week | Focus | Status |
|---|---|---|
| 1 — Selection & Planning | Target confirmed, scope/roles/environment agreed | ✅ Done |
| 2 — Core Journeys | Login, Inventory (incl. footer merge), Cart cases + bugs | ✅ Done |
| 3 — Checkout & Design | Checkout behavior, validation, remaining cases | ✅ Done |
| 4 — Implementation & Report | Automation framework implemented (Login, Inventory, Cart) on Java 25+ / Selenium 4.54.0 / TestNG 7.12.0; Allure report + final presentation pending | 🔄 In progress |

## Key risks

| Risk | Mitigation |
|---|---|
| ChromeDriver mismatch | WebDriverManager auto-management |
| Locators change on target site | POM centralizes locators |
| Flaky timing | Explicit waits (`WebDriverWait`), no `Thread.sleep` |
| Live orders | Synthetic data only |

## Deliverables (GitHub)

- Manual test cases (Sheets)
- Bug reports with evidence
- Automation framework (Java 25+ + Selenium 4.54.0 + TestNG 7.12.0 + Maven + WebDriverManager 6.4.1)
- Test Plan
- Test summary report with charts
- Final report
- Presentation (5–10 min)

Reference docs: `literature_review_purpose.pdf` and the infographic `.pptx` in this folder.

## References

- [SauceDemo](https://www.saucedemo.com/v1/index.html)
- [Selenium](https://www.selenium.dev/)
- [TestNG](https://testng.org/)
- [Maven](https://maven.apache.org/)
- [WebDriverManager](https://github.com/bonigarcia/webdrivermanager)
- [Allure](https://allurereport.org/)

---
*Student academic project for the DEPI Software Testing track. Swag Labs is a public testing site — no live customer or payment data is used.*
