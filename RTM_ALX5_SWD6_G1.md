# Requirements Traceability Matrix (RTM) — ALX5_SWD6_G1

**Swag Labs UI Testing and Automation — DEPI Software Testing Project • Group ALX5_SWD6_G1**

This matrix links every functional requirement to its user story, workbook test cases, recorded outcomes, linked bug records, and automation coverage — per the DEPI guideline that each test case is linked to its related user story and each bug is linked to its user story and test case(s).

**Source of truth:** `Swag Labs Manual test cases & Bug reports.xlsx`. Case and bug IDs are the workbook's own identifiers; this matrix introduces no new IDs.

## Coverage Summary

- **Manual cases mapped:** 261 / 261 (100%) across the 16 functional requirements.
- **Bug records mapped:** 59 / 59 rows (58 unique IDs — BUG 052 is recorded twice in the workbook with two related-case references).
- **Blocked cases:** TC_INV_104, TC-CHK-54, TC-CHK-82, TC-CHK-85, TC-CHK-86, TC-CHK-87 (6 total).
- **Automation:** automated methods trace to workbook case IDs listed in the Automation column; 15 of 16 requirements have automated coverage (FR-INV-02 sorting is covered manually only).

## Functional Requirements Traceability

| Requirement | User story | Workbook test cases | Result | Linked bugs | Automation |
|---|---|---|---|---|---|
| **FR-LOGIN-01** — Valid credentials open Inventory. | US-01 | TC-Login-01, TC-Login-09–12 | 4 P / 1 F / 0 B | BUG 040 | ✓ TC-Login-01, TC-Login-09 |
| **FR-LOGIN-02** — Locked-out account cannot enter the store and receives a message. | US-02 | TC-Login-05, TC_INV_021–022 | 3 P / 0 F / 0 B | — | ✓ TC-Login-05 |
| **FR-LOGIN-03** — Invalid credentials and missing required fields are rejected. | US-01 | TC-Login-02–04, TC-Login-08 | 3 P / 1 F / 0 B | BUG 039 | ✓ TC-Login-02, TC-Login-08 |
| **FR-LOGIN-04** — Password is masked; placeholders and login interactions are usable. | US-01 | TC-Login-06–07, TC-Login-13–28 | 13 P / 5 F / 0 B | BUG 041–045 | ✓ TC-Login-06, TC-Login-07, TC-Login-22, TC-Login-25 |
| **FR-INV-01** — Inventory presents its product cards and displayed values. | US-03 | TC_INV_001, TC_INV_012, TC_INV_018, TC_INV_023, TC_INV_041, TC_INV_043, TC_INV_049, TC_INV_061, TC_INV_063, TC_INV_076, TC_INV_082–085, TC_INV_102 | 10 P / 5 F / 0 B | BUG 003, BUG 014, BUG 017, BUG 026–027 | ✓ TC_INV_001, TC_INV_039, TC_INV_023, TC_INV_043, TC_INV_018, TC_INV_102 |
| **FR-INV-02** — Supported sort options reorder products. | US-04 | TC_INV_004–005, TC_INV_019–020, TC_INV_024, TC_INV_029–031, TC_INV_046, TC_INV_050–052, TC_INV_066, TC_INV_073–075, TC_INV_088, TC_INV_090–092 | 10 P / 10 F / 0 B | BUG 005, BUG 010, BUG 018, BUG 022, BUG 030–031 | — |
| **FR-INV-03** — Add/remove actions update product controls and cart state. | US-05 | TC_INV_002–003, TC_INV_011, TC_INV_013, TC_INV_025–026, TC_INV_032–034, TC_INV_038, TC_INV_044–045, TC_INV_053–054, TC_INV_058, TC_INV_064–065, TC_INV_069–072, TC_INV_079, TC_INV_086–087, TC_INV_093, TC_INV_099 | 18 P / 8 F / 0 B | BUG 001, BUG 004, BUG 008, BUG 012, BUG 019, BUG 024, BUG 028–029 | ✓ TC_INV_002, TC_INV_003, TC_INV_040, TC_INV_038 |
| **FR-INV-04** — Product selection opens corresponding details. | US-06 | TC_INV_006–007, TC_INV_027, TC_INV_035, TC_INV_047, TC_INV_055, TC_INV_067, TC_INV_077, TC_INV_094–096 | 6 P / 5 F / 0 B | BUG 009, BUG 013, BUG 020 | ✓ TC_INV_006, TC_INV_007 |
| **FR-INV-05** — Cart icon navigates to Cart. | US-07 | TC_INV_008, TC_INV_028, TC_INV_048, TC_INV_068, TC_INV_089 | 5 P / 0 F / 0 B | BUG 006, BUG 016, BUG 021 | ✓ TC_INV_008 |
| **FR-INV-06** — Side menu navigation, reset, and logout behave as expected. | US-08 | TC_INV_009–010, TC_INV_014–017, TC_INV_036–037, TC_INV_039–040, TC_INV_042, TC_INV_056–057, TC_INV_059–060, TC_INV_062, TC_INV_078, TC_INV_080–081, TC_INV_097–098, TC_INV_100–101 | 21 P / 2 F / 0 B | BUG 002, BUG 007, BUG 011, BUG 015, BUG 023, BUG 025 | ✓ TC_INV_009, TC_INV_010, TC_INV_041, TC_INV_042 |
| **FR-INV-07** — Footer visibility, links, and copyright are checked. | US-09 | TC_INV_103–120 | 15 P / 2 F / 1 B | BUG 032 | ✓ TC_INV_105, TC_INV_107, TC_INV_112 |
| **FR-CART-01** — Cart contents match products selected by the shopper. | US-05 / US-07 | TC-CART-02, TC-CART-06–11, TC-CART-14, TC-CART-17–21 | 8 P / 5 F / 0 B | BUG 033–037 | ✓ TC-CART-06, TC-CART-08 |
| **FR-CART-02** — Remove and checkout navigation actions are checked. | US-05 / US-10 | TC-CART-01, TC-CART-03–05, TC-CART-12–13, TC-CART-15–16 | 7 P / 1 F / 0 B | BUG 038 | ✓ TC-CART-04, TC-CART-12 |
| **FR-CHECKOUT-01** — Checkout overview reflects the cart's products and quantities. | US-10 | TC-CHK-1, TC-CHK-9–10, TC-CHK-12, TC-CHK-14, TC-CHK-17, TC-CHK-20, TC-CHK-28, TC-CHK-31, TC-CHK-33–34, TC-CHK-37, TC-CHK-39, TC-CHK-47, TC-CHK-50, TC-CHK-52–53, TC-CHK-55, TC-CHK-57, TC-CHK-60, TC-CHK-62, TC-CHK-70, TC-CHK-73, TC-CHK-75–76, TC-CHK-78, TC-CHK-80, TC-CHK-82, TC-CHK-85 | 18 P / 9 F / 2 B | BUG 047, BUG 049, BUG 058 | ✓ TC-CHK-1 |
| **FR-CHECKOUT-02** — Required customer information is validated before continuing. | US-10 | TC-CHK-3, TC-CHK-5–7, TC-CHK-13, TC-CHK-15–16, TC-CHK-18, TC-CHK-22, TC-CHK-24–27, TC-CHK-29, TC-CHK-32, TC-CHK-38, TC-CHK-41, TC-CHK-43–46, TC-CHK-48, TC-CHK-51, TC-CHK-58, TC-CHK-64, TC-CHK-66–69, TC-CHK-71, TC-CHK-74, TC-CHK-81, TC-CHK-86, TC-CHK-88–91 | 19 P / 17 F / 1 B | BUG 046, BUG 048, BUG 050–051, BUG 053–054, BUG 057 | ✓ TC-CHK-88 |
| **FR-CHECKOUT-03** — Finish completes checkout and shows confirmation. | US-10 | TC-CHK-2, TC-CHK-4, TC-CHK-8, TC-CHK-11, TC-CHK-19, TC-CHK-21, TC-CHK-23, TC-CHK-30, TC-CHK-35–36, TC-CHK-40, TC-CHK-42, TC-CHK-49, TC-CHK-54, TC-CHK-56, TC-CHK-59, TC-CHK-61, TC-CHK-63, TC-CHK-65, TC-CHK-72, TC-CHK-77, TC-CHK-79, TC-CHK-83–84, TC-CHK-87, TC-CHK-92 | 20 P / 4 F / 2 B | BUG 052, BUG 055–056 | ✓ TC-CHK-19 |

*Mapping note:* workbook cases not described by a listed requirement verbatim (e.g., Checkout **Cancel** flows, checkout-page quantity checks, checkout-button placement) are mapped to the closest functional requirement of their module so that every case traces to a requirement.

## Non-functional Requirements Traceability

| NFR | Requirement | Verified by |
|---|---|---|
| NFR-01 | Chrome with managed driver resolution | `config.properties` (browser=chrome) + WebDriverManager in `BaseTest` |
| NFR-02 | Explicit waits, no fixed sleeps | `BasePage`/`WaitUtils` wait helpers used by all page objects |
| NFR-03 | Page Object Model | `pages/` package: BasePage + Login/Inventory/Cart/Checkout page objects |
| NFR-04 | Maven + TestNG repeatable execution | `pom.xml` + `src/test/resources/testng.xml` suites |
| NFR-05 | Demo accounts and synthetic data only | workbook Test Data fields; `config.properties` credentials |
| NFR-06 | Bug reproduction details and evidence in the workbook | workbook Bug Report sheet: steps, evidence links |
