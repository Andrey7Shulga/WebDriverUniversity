# WebDriverUniversity

UI test automation project based on
[WebDriverUniversity](http://webdriveruniversity.com/index.html).

The project contains automated browser tests covering interactive UI
components and common web application scenarios.

## Technology Stack

-   **Java 21**
-   **Maven** --- build and dependency management
-   **Selenium WebDriver 4.39.0** --- browser automation
-   **JUnit 5.13.4** --- test framework
-   **AssertJ 3.17.2** --- fluent assertions
-   **SLF4J 2.0.17** --- logging facade
-   **Logback 1.5.18** --- logging implementation
-   **Allure 2.35.6** --- test reporting

Selenium Manager is used for browser driver management. No separate
WebDriverManager dependency or manual driver configuration is required.

## Project Structure

The project follows the Page Object Model (POM) design pattern.

``` text
src
└── test
    ├── java
    │   ├── bigtraining
    │   │   ├── components       # Reusable UI components and helpers
    │   │   ├── listeners        # JUnit 5 extensions
    │   │   ├── pages            # Page Object classes
    │   │   └── tests            # Test setup and test scenarios
    │   └── dataprovider         # Test data providers
    └── resources
        ├── 111.txt              # File upload test data
        ├── junit-platform.properties
        └── logback-test.xml
```

## Covered Sections

-   **CONTACT US** --- contact form validation and data-driven tests.
-   **BUTTON CLICKS** --- WebElement click, JavaScript click and Actions
    click.
-   **TODO LIST** --- adding and deleting list items.
-   **DROPDOWN MENU(S), CHECKBOXE(S) & RADIO BUTTON(S)** --- dropdowns,
    checkboxes and radio buttons.
-   **ACTIONS** --- drag and drop, double click, hover and click and
    hold.
-   **ANNOYING POPUP & ALERTS!** --- popup windows and JavaScript
    alerts.
-   **ACCORDION & TEXT AFFECTS (APPEAR & DISAPPEAR)** --- accordion
    interaction and dynamic text.
-   **DATEPICKER** --- date picker interaction.
-   **FILE UPLOAD** --- file upload functionality.
-   **AUTOCOMPLETE TEXTFIELD** --- autocomplete suggestions.

## Prerequisites

Make sure the following software is installed:

-   Java Development Kit (JDK) 21
-   Apache Maven
-   Google Chrome
-   Git

### Verify Java

``` bash
java -version
```

The output should show Java 21.

Check the Java compiler:

``` bash
javac -version
```

### Verify Maven

``` bash
mvn -version
```

Maven should use Java 21.

### Install Java and Maven (Ubuntu/Debian)

If they are not installed:

``` bash
sudo apt update
sudo apt install openjdk-21-jdk maven git -y
```

Verify the installation:

``` bash
java -version
mvn -version
```

### Install Java and Maven (Windows)

The following instructions use **Windows Package Manager (winget)**. Run
the commands in PowerShell or Windows Terminal.

Install JDK 21:

``` powershell
winget install EclipseAdoptium.Temurin.21.JDK
```

Install Apache Maven:

``` powershell
winget install Apache.Maven
```

Install Git if it is not already installed:

``` powershell
winget install Git.Git
```

Close and reopen the terminal so that updated environment variables are
loaded. Then verify the installations:

``` powershell
java -version
javac -version
mvn -version
git --version
```

Make sure `java -version` and the Java version reported by
`mvn -version` show Java 21. If `winget` is unavailable, install JDK 21
and Maven using their official installers and configure `JAVA_HOME` and
`PATH` as required.

Make sure Google Chrome is installed before running the UI tests.

## Getting Started

Clone the repository:

``` bash
git clone https://github.com/Andrey7Shulga/WebDriverUniversity.git
```

Navigate to the project directory:

``` bash
cd WebDriverUniversity
```

## Running Tests

Run the complete test suite:

``` bash
mvn clean test
```

Run a specific test method:

``` bash
mvn -Dtest=Testing#toDoList test
```

Replace `toDoList` with the name of the test method you want to execute.

Run all test methods from the `Testing` class:

``` bash
mvn -Dtest=Testing test
```

Maven test execution reports are generated in:

``` text
target/surefire-reports/
```

## Allure Reports

Allure is integrated with JUnit 5 to provide detailed test execution
reports.

The integration includes:

-   Named test steps.
-   Test execution lifecycle information.
-   Screenshots attached automatically when a test fails.
-   Test results stored in Allure results format.

### 1. Run tests

``` bash
mvn clean test
```

Allure results are generated in:

``` text
target/allure-results/
```

### 2. Generate the HTML report

``` bash
mvn allure:report
```

The generated HTML report is available in:

``` text
target/site/allure-maven-plugin/
```

Open `index.html` in a browser to inspect the report.

### 3. Serve the report

Alternatively, run:

``` bash
mvn allure:serve
```

This command generates the report and starts a local web server to
display it in a browser.

The Allure Maven plugin downloads the required Allure Commandline
distribution automatically.

## Logging

The project uses SLF4J with Logback.

The test logging configuration is located at:

``` text
src/test/resources/logback-test.xml
```

Test execution logs are printed to the console.
