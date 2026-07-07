# Cucumber Framework Setup Guide

## Project Fixed - Files Added/Updated

The following issues have been resolved:

### 1. **Added Missing Imports**
   - `BaseTest.java` - Added imports for WebDriver, Logger, DesiredCapabilities, ChromeDriver, EdgeDriver, FirefoxDriver, Platform, URI, URL, By, WebElement
   - `BasePage.java` - Added imports for WebDriver and PageFactory

### 2. **Fixed File Extensions**
   - Created `TestRunner.java` (was missing .java extension)
   - Created `Hooks.java` (was missing .java extension)

### 3. **Created Missing Classes**
   - `ExtentManager.java` - Manages Extent Reports singleton instance
   - `ExtentTestManager.java` - Manages ExtentTest objects using ThreadLocal

### 4. **Updated POM.xml**
   - Added missing dependencies (Log4j, commons-io, junit, extentreports)
   - Added Maven compiler plugin configuration
   - Added Maven surefire plugin configuration for test execution

### 5. **Updated Eclipse Configuration**
   - Updated `.classpath` to include Maven configuration
   - Updated `.project` to include Maven builder and nature

## Setup Instructions

### Prerequisites
- Java 11 or higher installed
- Maven 3.6+ installed
- Eclipse IDE with Maven support (or install m2e plugin)
- Chrome/Firefox/Edge browser for local test execution

### Step 1: Configure Project in Eclipse

1. **Import Project:**
   - File → Import → Maven → Existing Maven Projects
   - Select the `cucumber-framework-new` folder
   - Click Finish

2. **Update Maven Dependencies:**
   - Right-click on project → Maven → Update Project
   - Select "Force Update of Snapshots/Releases"
   - Click OK

### Step 2: Verify Configuration

After updating Maven dependencies, Eclipse should automatically resolve all imports. If errors persist:

1. **Clean Eclipse Build:**
   - Project → Clean → Clean All Projects
   - Wait for rebuild

2. **Refresh Maven:**
   - Right-click project → Maven → Reload Projects

### Step 3: Configuration Files

**config.properties** (`src/test/resources/config.properties`)
```properties
browser=chrome                           # Options: chrome, firefox, edge
URL=https://automationexercise.com       # Application URL
Execution_env=local                      # Options: local, remote
os=windows                               # Options: windows, mac
```

**log4j2.xml** (`src/test/resources/log4j2.xml`)
- Configured with console and file appenders
- Logs saved to `logs/automation.log`

## Project Structure

```
src/test/
├── java/
│   ├── base/
│   │   └── BaseTest.java                # Base class for WebDriver initialization
│   ├── hooks/
│   │   └── Hooks.java                   # Cucumber hooks (Before/After)
│   ├── pages/
│   │   ├── BasePage.java                # Base page object class
│   │   ├── HomePage.java
│   │   ├── LoginPage.java
│   │   ├── ProductsPage.java
│   │   └── SignupPage.java
│   ├── reports/
│   │   ├── ExtentManager.java           # Extent Report manager
│   │   └── ExtentTestManager.java       # Extent Test ThreadLocal management
│   ├── runner/
│   │   └── TestRunner.java              # Cucumber test runner
│   ├── stepdefinitions/
│   │   ├── LoginSteps.java
│   │   ├── ProductCartSteps.java
│   │   └── SignUpSteps.java
│   └── utilities/
│       ├── ConfigReader.java
│       ├── EnvironmentUtils.java
│       ├── LoggerUtils.java
│       ├── ScreenshotUtils.java
│       ├── WaitUtils.java
│       └── WebActions.java
└── resources/
    ├── config.properties                # Configuration
    ├── log4j2.xml                       # Logging configuration
    └── features/
        ├── Login.feature
        ├── SignUp.feature
        └── Product&Cart.feature
```

## Running Tests

### From Eclipse
1. Right-click `TestRunner.java`
2. Run As → JUnit Test

### From Command Line (Maven)
```bash
# Run all tests
mvn test

# Run specific test runner
mvn test -Dtest=TestRunner

# Run with specific tags
mvn test -Dcucumber.options="--tags @smoke"

# Override configuration
mvn test -Dbrowser=firefox -Denv=local
```

### From Command Line (Cucumber)
```bash
# Using Cucumber CLI
mvn exec:java -Dexec.mainClass="io.cucumber.cli.Main" -Dexec.args="src/test/resources/features --glue stepdefinitions,hooks"
```

## Key Features

### 1. **Multi-Browser Support**
   - Chrome, Firefox, Edge browsers
   - Local and Selenium Grid execution

### 2. **Extent Reporting**
   - HTML reports generated to `target/cucumber-reports/`
   - Screenshots captured on failure
   - Integration with Cucumber JSON reports

### 3. **Logging**
   - Log4j2 logging configured
   - Console and file-based logging
   - Logs saved to `logs/automation.log`

### 4. **Page Object Model**
   - Centralized element locators
   - Reusable action methods
   - Extensible page hierarchy

### 5. **Utility Classes**
   - **WebActions**: Common Selenium interactions
   - **WaitUtils**: Explicit wait helpers
   - **ConfigReader**: Property file configuration
   - **ScreenshotUtils**: Screenshot capture and embedding

## Troubleshooting

### Import Errors in TestRunner.java
**Solution:** Update Maven dependencies
- Right-click project → Maven → Update Project
- Or: Clean and rebuild project

### WebDriver Initialization Fails
**Check:**
1. Chrome/Firefox/Edge browser installed
2. `config.properties` has correct values
3. WebDriver is compatible with browser version

### Screenshot Not Found in Reports
**Check:**
1. `screenshots/` folder is created in project root
2. Verify write permissions
3. Check file path in `ScreenshotUtils.java`

### Tests Not Picked Up by Runner
**Verify:**
1. Feature files in `src/test/resources/features/`
2. Step definitions in `src/test/java/stepdefinitions/`
3. Glue path in `TestRunner.java` matches package names
4. Tags in feature files match runner configuration

## Dependencies

All dependencies are specified in `pom.xml`:
- Selenium: 4.29.0
- Cucumber: 7.27.0
- Log4j: 2.23.1
- ExtentReports: 5.1.1
- JUnit: 4.13.2
- Commons IO: 2.15.1

## Next Steps

1. **Configure WebDriver Manager** (Optional)
   - Add WebDriverManager dependency to automate driver management
   - Update `BaseTest.java` to use WebDriverManager

2. **Add Data-Driven Tests** (Optional)
   - Integrate Excel/CSV reader for test data
   - Implement DataTable converters

3. **CI/CD Integration** (Optional)
   - Configure Jenkins/GitHub Actions pipeline
   - Add parallel execution configuration

## Support

For issues or questions:
1. Check logs in `logs/automation.log`
2. Review Extent Report in `target/cucumber-reports/`
3. Verify configuration in `src/test/resources/config.properties`
