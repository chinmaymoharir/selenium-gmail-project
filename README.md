# Selenium Gmail Login - Java TestNG Project

Automated test for Gmail login flow using Selenium WebDriver, Java, and TestNG.

## Prerequisites

- Java 17+
- Maven 3.8+
- Google Chrome browser installed

## Setup

1. Update the email in `src/test/resources/testng.xml` (replace `your-email@gmail.com` with your actual email)
2. Install dependencies:
   ```bash
   mvn clean install -DskipTests
   ```

## Run Tests

```bash
mvn test
```

## Project Structure

```
src/test/java/
├── pages/
│   └── GmailLoginPage.java    # Page Object for Gmail login
├── tests/
│   └── GmailLoginTest.java    # TestNG test class
src/test/resources/
└── testng.xml                  # TestNG suite configuration
```
