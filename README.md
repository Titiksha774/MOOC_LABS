# Software Testing Lab: Selenium + TestNG

Automated UI test for a login page, written for my semester 6 software testing course using **Selenium WebDriver**, **TestNG** and the **Page Object Model**.

## What it does

- `src/LoginPage.java`: page object for the login form. It holds the locators (`By.id("username")`, `By.id("password")`, the submit button) and the actions (`enterUsername`, `enterPassword`, `clickLogin`).
- `src/LoginTest.java`: TestNG test that opens [the-internet.herokuapp.com/login](https://the-internet.herokuapp.com/login) in Chrome, logs in with the site's public demo account through the page object, and checks that the browser lands on the secure area.
- `test-output/`: the TestNG HTML and JUnit reports from a run.

## Running

1. Install Java (JDK 11+) and Google Chrome.
2. Make sure `lib/chromedriver.exe` matches your Chrome version (download it from the [Chrome for Testing](https://googlechromelabs.github.io/chrome-for-testing/) page if not).
3. Add the JARs in `lib/` (Selenium 4.39, TestNG 7.6) to the classpath in your IDE and run `LoginTest` as a TestNG test.

## Tools

Java, Selenium WebDriver 4, TestNG, ChromeDriver.
