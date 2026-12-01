# Requirements Traceability Matrix (RTM) — ALX5_SWD6_G1

**Swag Labs UI Testing and Automation — DEPI Software Testing Project • Group ALX5_SWD6_G1**

This matrix links every functional requirement to its user story, workbook test coverage, recorded outcomes, linked bug records, and automation status — per the DEPI guideline that each test case is linked to its related user story and each bug is linked to its user story and test case(s).

**Source of truth:** `Swag Labs Manual test cases & Bug reports.xlsx`. All case and bug identifiers live in the workbook only; this matrix reports counts and outcomes without duplicating individual case IDs.

## Coverage Summary

- **Manual cases mapped:** 261 / 261 (100%) across the 16 functional requirements — no unmapped case.
- **Bug records mapped:** 59 / 59 rows (58 unique IDs — BUG 052 is recorded twice in the workbook with two related-case references).
- **Blocked cases:** 6 total — 1 Inventory (footer), 5 Checkout.
- **Automation:** 15 of 16 requirements have automated coverage (FR-INV-02 sorting is covered manually only).
- **Detailed case-to-requirement mapping** is maintained in the workbook sheets; the automation source descriptions reference the same workbook IDs.

## Functional Requirements Traceability

| Requirement | User story | Workbook cases | Result | Linked bugs | Automation |
|---|---|---|---|---|---|
| **FR-LOGIN-01** — Valid credentials open Inventory. | US-01 | 5 cases | 4 P / 1 F / 0 B | BUG 040 | ✓ Automated |
| **FR-LOGIN-02** — Locked-out account cannot enter the store and receives a message. | US-02 | 3 cases | 3 P / 0 F / 0 B | — | ✓ Automated |
| **FR-LOGIN-03** — Invalid credentials and missing required fields are rejected. | US-01 | 4 cases | 3 P / 1 F / 0 B | BUG 039 | ✓ Automated |
| **FR-LOGIN-04** — Password is masked; placeholders and login interactions are usable. | US-01 | 18 cases | 13 P / 5 F / 0 B | BUG 041–045 | ✓ Automated |
| **FR-INV-01** — Inventory presents its product cards and displayed values. | US-03 | 15 cases | 10 P / 5 F / 0 B | BUG 003, BUG 014, BUG 017, BUG 026–027 | ✓ Automated |
| **FR-INV-02** — Supported sort options reorder products. | US-04 | 20 cases | 10 P / 10 F / 0 B | BUG 005, BUG 010, BUG 018, BUG 022, BUG 030–031 | — Manual |
| **FR-INV-03** — Add/remove actions update product controls and cart state. | US-05 | 26 cases | 18 P / 8 F / 0 B | BUG 001, BUG 004, BUG 008, BUG 012, BUG 019, BUG 024, BUG 028–029 | ✓ Automated |
| **FR-INV-04** — Product selection opens corresponding details. | US-06 | 11 cases | 6 P / 5 F / 0 B | BUG 009, BUG 013, BUG 020 | ✓ Automated |
| **FR-INV-05** — Cart icon navigates to Cart. | US-07 | 5 cases | 5 P / 0 F / 0 B | BUG 006, BUG 016, BUG 021 | ✓ Automated |
| **FR-INV-06** — Side menu navigation, reset, and logout behave as expected. | US-08 | 23 cases | 21 P / 2 F / 0 B | BUG 002, BUG 007, BUG 011, BUG 015, BUG 023, BUG 025 | ✓ Automated |
| **FR-INV-07** — Footer visibility, links, and copyright are checked. | US-09 | 18 cases | 15 P / 2 F / 1 B | BUG 032 | ✓ Automated |
| **FR-CART-01** — Cart contents match products selected by the shopper. | US-05 / US-07 | 13 cases | 8 P / 5 F / 0 B | BUG 033–037 | ✓ Automated |
| **FR-CART-02** — Remove and checkout navigation actions are checked. | US-05 / US-10 | 8 cases | 7 P / 1 F / 0 B | BUG 038 | ✓ Automated |
| **FR-CHECKOUT-01** — Checkout overview reflects the cart's products and quantities. | US-10 | 29 cases | 18 P / 9 F / 2 B | BUG 047, BUG 049, BUG 058 | ✓ Automated |
| **FR-CHECKOUT-02** — Required customer information is validated before continuing. | US-10 | 37 cases | 19 P / 17 F / 1 B | BUG 046, BUG 048, BUG 050–051, BUG 053–054, BUG 057 | ✓ Automated |
| **FR-CHECKOUT-03** — Finish completes checkout and shows confirmation. | US-10 | 26 cases | 20 P / 4 F / 2 B | BUG 052, BUG 055–056 | ✓ Automated |

*Mapping note:* workbook cases not described by a listed requirement verbatim (e.g., Checkout **Cancel** flows, checkout-page quantity checks, checkout-button placement) are mapped to the closest functional requirement of their module so that every case traces to a requirement. The full case-level mapping is available in the workbook.

## Non-functional Requirements Traceability

| NFR | Requirement | Verified by |
|---|---|---|
| NFR-01 | Chrome with managed driver resolution | `config.properties` (browser=chrome) + WebDriverManager in `BaseTest` |
| NFR-02 | Explicit waits, no fixed sleeps | `BasePage`/`WaitUtils` wait helpers used by all page objects |
| NFR-03 | Page Object Model | `pages/` package: BasePage + Login/Inventory/Cart/Checkout page objects |
| NFR-04 | Maven + TestNG repeatable execution | `pom.xml` + `src/test/resources/testng.xml` suites |
| NFR-05 | Demo accounts and synthetic data only | workbook Test Data fields; `config.properties` credentials |
| NFR-06 | Bug reproduction details and evidence in the workbook | workbook Bug Report sheet: steps, evidence links |
