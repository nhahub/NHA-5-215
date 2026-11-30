# Requirements Gathering — Swag Labs Automated UI Testing (DEPI · Group G1)

Elicitation and analysis record for the project, following `requirements_gathering_steps.pdf`: stakeholders → approach → elicitation → documentation → prioritization (MoSCoW) → verification → change control.

## 1. Stakeholders

| Stakeholder | Interest |
|---|---|
| Ahmed Halim (Lecturer / Supervisor) | Supervises scope, reviews deliverables, accepts the project |
| DEPI instructors / evaluators | Assess scope coverage, POM automation, evidence, presentation |
| Omnia Ahmed Mohamed (Team Leader) | Inventory tester (products/sort), coordination, final report |
| Mohamed Ali Abdelrahman (Sub Leader) | Login tests, automation review |
| Eman Abd Elhady Hassan | Cart tests |
| Reham Hesham Roshdy Mohamed | Inventory tester (footer links & copyright) |
| Mai Ramadan Mahmoud Ahmed | Checkout tests |
| SauceDemo site (https://www.saucedemo.com/v1) | Public demo target — no real stakeholder, read-only use |

## 2. Approach

- Objective: POM-based Selenium suite verifying the main shopper journeys (Login → Inventory → Cart → Checkout) on Swag Labs.
- Elicitation technique: interface shadowing — systematic walkthrough of every page/user, recorded as manual cases in `Swag Labs Test Design.xlsx`.
- Timeline: 4 weeks (selection → core journeys → checkout/design → automation & report).

## 2. User Stories & Use Cases

### 2.1 User Stories

| ID | User Story |
|---|---|
| US-01 | As a shopper, I want to log in with valid credentials so that I can access the inventory. |
| US-02 | As a locked-out user, I want to see a clear error so that I understand I cannot access the store. |
| US-03 | As a shopper, I want to browse 6 products with name, image, and price. |
| US-04 | As a shopper, I want to sort products (A–Z, Z–A, price low–high/high–low). |
| US-05 | As a shopper, I want to add/remove products and see the cart badge update. |
| US-06 | As a shopper, I want to open product details from title or image. |
| US-07 | As a shopper, I want to navigate to the cart page from the cart icon. |
| US-08 | As a shopper, I want to use the side menu (reset, logout, about, all items). |
| US-09 | As a shopper, I want the footer (social links, copyright) to be visible and working. |
| US-10 | As a shopper, I want to complete checkout with synthetic data. |

### 2.2 Use Cases (Inventory page focus)

- **UC-INV-01 Login & Land on Inventory:** valid user signs in → lands on /inventory.html with 6 products.
- **UC-INV-02 Sort Products:** select sort option → grid reorders accordingly.
- **UC-INV-03 Add/Remove Cart:** click Add to cart → button flips to Remove, badge increments; click Remove → reverts.
- **UC-INV-04 Product Details:** click title/image → redirect to /inventory-item.html with correct product.
- **UC-INV-05 Side Menu:** open/close menu; reset clears cart; logout exits; About links out; All Items returns.
- **UC-INV-06 Footer:** social icons present, links open new tabs, copyright text accurate.
- **UC-INV-07 Refresh Persistence:** cart items persist after page refresh.
- **UC-INV-08 Mobile Layout:** products stack in single column at 375×667.

---

## 3. Functional requirements by page

### 3.1 Login page (Supervisor: Ahmed Halim — tester: Mohamed Ali)

The Login page is the gate of the application: every shopper journey starts here, so its requirements focus on who gets in, who stays out, and how clearly the page explains itself. A valid user (`standard_user` / `secret_sauce`) must sign in and land on the Inventory page, while a locked-out user must be stopped with a clear error message and an invalid or unknown user must be rejected the same way. Empty username or password fields must trigger field-level validation instead of a silent failure, and the password field must mask input. The page must also behave on its own surface: placeholders guide the user, and opening a private URL (such as the inventory address) without signing in must not bypass the gate. All 21 login cases (TC-L-01…TC-L-21) are documented in the Login sheet — valid, invalid, locked-out, empty-field, masking, placeholders, and direct-URL access — and await execution. Related demo users: `standard_user`, `locked_out_user`, `invalid_user`, plus the behavior-variant users below that also pass through this page.

| ID | Requirement | Test cases |
|---|---|---|
| FR-LOGIN-01 | Valid user signs in and lands on Inventory | TC-L (valid-credential cases) |
| FR-LOGIN-02 | Locked-out user is blocked with an error message | TC-L (locked-out cases) |
| FR-LOGIN-03 | Invalid/empty credentials show validation errors | TC-L (invalid/empty cases) |

### 3.2 Inventory page (Supervisor: Ahmed Halim — testers: Omnia Ahmed + Reham Hesham)

The Inventory page is the heart of the project and its largest scope: 113 documented cases (TC_INV_001…TC_INV_113), all executed — 82 passed, 30 failed, 1 blocked. It must list the 6 products with correct name, image, and price, and the four sort modes (name A–Z/Z–A, price low–high/high–low) must actually reorder the grid. Adding a product must flip its button to Remove and raise the cart badge, and removing it must reverse both; the title and the image of each product must open that same product's details page, never a neighbor's. The side menu and the footer live inside this page's scope: the burger menu must open and close, Reset App State must clear the cart, Logout must return to login (with the back button blocked), the About link must point to saucedemo's site, and the footer area must be visible with working social links and an accurate copyright line (TC_INV_103…TC_INV_113, tested by Reham). Behavior is verified per demo user: `standard_user` is the clean baseline, `locked_out_user` never reaches the page by design, `problem_user` shows broken images, dead sorting, off-by-one details and odd items that cannot be added, `error_user` throws on add/remove with a Backtrace alert on sorting, `visual_user` shifts controls and randomizes prices, and `performance_glitch_user` loads in about 5 seconds then works normally.

| ID | Requirement | Test cases |
|---|---|---|
| FR-INV-01 | Inventory lists 6 products with name, image, price | TC_INV_001…TC_INV_010 |
| FR-INV-02 | Sorting (A–Z, Z–A, price low–high/high–low) reorders products | TC_INV_004/005/046/047 |
| FR-INV-03 | Add/remove updates button state and cart badge | TC_INV_002/003/040 |
| FR-INV-04 | Title/image open the correct product details page | TC_INV_006/007 |
| FR-INV-05 | Cart icon navigates to the Cart page | TC_INV_008 |
| FR-INV-06 | Side menu opens/closes; Reset clears cart; Logout exits; About links out | TC_INV_009/010/041/042 (+footer TC_INV_104) |
| FR-INV-07 | Refresh keeps cart; prices use $X.XX format; multi-add badge counts | TC_INV_038/039/040 |
| FR-INV-08 | Footer area: visible on Inventory, social links work, copyright correct | TC_INV_103…TC_INV_113 |

### 3.3 Cart page (Supervisor: Ahmed Halim — tester: Eman Abd Elhady)

The Cart page is a separate stop between browsing and paying, and its requirements focus on honesty: what the shopper sees here must match exactly what was added. Added items must appear with correct names, quantities, and totals, including multi-unit additions; removing an item must take it out cleanly; the cart must survive a refresh; and a visible entry must lead into checkout. Coverage is still thin — 10 cases documented (TC-CART-01…TC-CART-10), only 1 executed so far (failed), 9 remaining — and the first execution already exposed the page's key defect: more than one unit of the same product cannot be added (BUG_CART_001), with 5 cart bugs logged in total. The requirements below therefore double as the execution backlog: each row must be run, and the quantity/totals math must be re-verified once the single-unit defect is fixed.

| ID | Requirement | Test cases |
|---|---|---|
| FR-CART-01 | Cart lists added items with quantity and totals | TC-CART-01…TC-CART-10 |
| FR-CART-02 | Items can be removed; cart persists; checkout entry works | TC-CART (remove/persist cases) |

### 3.4 Checkout page (Supervisor: Ahmed Halim — tester: Mai Ramadan)

The Checkout page closes the journey and its requirements focus on safe completion with fake data only. The form must accept synthetic personal details, reject bad input through field validation (empty or malformed values must block progress with a message), then show an overview that matches the cart before the final confirmation message appears. Nothing here may touch real customer or payment data — every value is academic test data by design. This page is the least documented part of the suite: the Checkout sheet currently holds placeholder rows only, so FR-CHECKOUT-01/02 below are the specification that Mai's upcoming cases must cover, following the same sheet format (steps, expected result, status, evidence) used by the other three pages.

| ID | Requirement | Test cases |
|---|---|---|
| FR-CHECKOUT-01 | Synthetic data fills the form; validation blocks bad input | Checkout sheet (to document) |
| FR-CHECKOUT-02 | Overview review then order confirmation | Checkout sheet (to document) |

Covered demo users (all pages): `standard_user`, `locked_out_user`, `problem_user`, `performance_glitch_user`, `error_user`, `visual_user`, `invalid_user` (password: `secret_sauce`).

## 4. Non-functional requirements

| ID | Requirement |
|---|---|
| NFR-01 | Runs on current Chrome via WebDriverManager (no manual driver setup) |
| NFR-02 | Explicit waits (`WebDriverWait`) — no `Thread.sleep`, no flaky timing |
| NFR-03 | POM pattern: one class per page, locators centralized |
| NFR-04 | TestNG groups per automation type: smoke / functional / regression (+ planned data-driven, cross-user) |
| NFR-05 | Synthetic data only — no real customer or payment data |
| NFR-06 | Every logged bug has a screenshot or screen recording |

## 5. Constraints (Won't have)

- No access to, or modification of, any private backend/database of the demo site.
- No real orders or payments; no performance/security testing.
- No API testing (Postman out of scope) — UI automation types only.
- Demo users are intentionally broken (`problem_user`, `error_user`, `visual_user`): manual/known-bug coverage, automated asserts on `standard_user` only.

## 6. MoSCoW prioritization

- **Must:** FR-LOGIN-01/02, FR-INV-01/03/05, FR-CART-01, NFR-03/05.
- **Should:** FR-INV-02/04/06/07/08, FR-CART-02, FR-LOGIN-03, NFR-01/02/04.
- **Could:** FR-CHECKOUT-01/02 automation, data-driven sort provider, cross-user denial run, Allure history trends.
- **Won't:** Section 5 constraints.

## 7. Verification & traceability

- Each FR maps to workbook cases (§3); execution status lives in `TEST-SUMMARY-REPORT.md` (Inventory 113/113 executed, 82 passed, 30 failed, 1 blocked footer case TC-INV-104).
- Bug evidence: `evidence/annotated_bug/`, `evidence/annotated_tc/`, per-user `.mp4` recordings.
- Dashboard sheet formulas count cases/results live from each module sheet.

## 8. Change control (baseline updates)

| Date | Change | Impact |
|---|---|---|
| 2026-11-18 | Home Page renamed to Inventory (`TC_HOME_*` → `TC_INV_*`); Side Menu sheet removed (covered by TC_INV_009/010/041/042/043) | IDs updated in sheets + Bug Report refs |
| 2026-11-19 | Team reduced to 5 (Abdallah withdrawn); names dual; roles note Inventory sub-parts | Infographics, README, planning updated |
| 2026-11-19 | API testing removed from scope; automation types defined (Smoke/Functional/Regression/Data-Driven/Cross-User) | Docs, decks, TestNG groups in `InventoryTests.java` |
| 2026-11-19 | Footer sheet merged into Inventory as TC_INV_103…TC_INV_113 (testers: Omnia + Reham); 12 empty duplicates dropped | Workbook, Dashboard, metrics, Full infographic updated |
| 2026-11-30 | Evidence column in `Swag Labs Manual test cases &Bug reports.xlsx` (Bug Report sheet): 37 embedded images removed and replaced with a single Google Drive folder link (https://drive.google.com/drive/folders/1_UAfxFK7CwU4ITmUSc6FkEed8uYsmNpN?usp=sharing); 13 existing OneDrive links retained | Lighter workbook, evidence still traceable via NFR-06 (screenshots/recordings) |
| 2026-11-30 | Toolchain upgraded to latest: Java 17 → Java 25 (source/target 25), Selenium 4.27.0 → 4.54.0, TestNG 7.10.2 → 7.12.0, WebDriverManager 5.9.2 → 6.4.1, Allure 2.29.0 → 2.35.3, aspectjweaver 1.9.22.1 → 1.9.27, maven-surefire-plugin 3.5.2 → 3.5.4. Environment: JDK 25 (Temurin/OpenJDK 25) set as default | Java 25+ baseline established across project |
| 2026-11-30 | Full project file refresh: docs (README, Test Summary, Requirements, Bug Summary, Test Plan) updated for consistency; Java 25+ confirmed across pom, docs, and IDE config; automation metrics aligned with current TestNG suite | All project files aligned to Java 25+ and current project state |
