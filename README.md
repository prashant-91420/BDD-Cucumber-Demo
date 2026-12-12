# BDD Cucumber Selenium Demo

UI test project for [SauceDemo](https://www.saucedemo.com) built with:

- Java 21
- Selenium 4
- Cucumber 7 (JUnit Platform Suite engine)
- JUnit 5
- Extent Reports

## Project layout

```
src/test/java
  hooks/Hooks.java              # creates and quits one WebDriver per scenario
  runner/TestRunner.java        # Cucumber JUnit Platform suite
  stepdefinitions/LoginSteps.java
src/test/resources
  features/SwagLogin.feature    # Cucumber features (selected as classpath:features)
  extent.properties             # Extent Spark report configuration
  log4j2.xml                    # Logging configuration
```

## Running the tests

```bash
mvn clean test
```

Headless (useful on CI or when no browser window should open):

```bash
mvn clean test -Dheadless=true
```

Maven automatically downloads the Chrome driver that matches the installed
Chrome via Selenium Manager, so no manual driver setup is required.

## Reports

| Report | Location |
|---|---|
| Cucumber HTML | `target/cucumber-reports/cucumber.html` |
| Cucumber JSON / JUnit XML | `target/cucumber-reports/cucumber.json`, `cucumber.xml` |
| Extent Spark | `target/extent-reports/SparkReport.html` |
| Surefire | `target/surefire-reports/` |

A screenshot is attached to the Cucumber/Extent report whenever a scenario fails.

## Notes

- The browser is created in `Hooks` and shared with the step definitions via
  `Hooks.getDriver()`. Do not create a `WebDriver` inside step definitions, or a
  second browser will be started and one of them will never be closed.
- SauceDemo prefixes validation messages with `Epic sadface: `, so the
  `error message should display` step checks that the message *contains* the
  expected text.
