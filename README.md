# Selenium SauceDemo Tests
 
UI test automation for [SauceDemo](https://www.saucedemo.com/).
 
**Stack:** Java 17, Selenium 4, TestNG, Maven, Page Object Model, GitHub Actions.
 
## What this project does
Automates the main user flows of SauceDemo: each test opens Chrome, performs the steps like a real user, and verifies the result.
 
## Automated scenarios
 
| # | Scenario | Steps | Expected result |
|---|----------|-------|-----------------|
| 1 | Valid login | Log in with `standard_user` | Products page opens |
| 2 | Wrong password | Log in with an incorrect password | "Do not match" error |
| 3 | Locked user | Log in with `locked_out_user` | "Locked out" error |
| 4 | Empty username | Submit without a username | "Username is required" error |
| 5 | Empty password | Submit without a password | "Password is required" error |
| 6 | End-to-end purchase | Log in, add the backpack to cart, open cart, checkout, enter details, finish | "Thank you for your order!" message |
 
## Run
Requires JDK 17+, Maven and Google Chrome.
 
```bash
mvn test                  # with browser window
mvn test -Dheadless=true  # headless
```
 
## Structure
```
src/test/java/com/saucedemo/
├── base/    # driver setup and teardown
├── pages/   # page objects
└── tests/   # test classes
```
 
