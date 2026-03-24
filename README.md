# Selenium Java Maven TestNG Project

This project demonstrates a basic Selenium test using Java, Maven, and TestNG.

## Structure
- `pom.xml`: Maven configuration with Selenium and TestNG dependencies
- `src/test/java/SampleSeleniumTest.java`: Sample TestNG test using Selenium WebDriver

## Prerequisites
- Java 8 or higher
- Maven
- Chrome browser
- [ChromeDriver](https://sites.google.com/a/chromium.org/chromedriver/) (should be in your PATH or specify its location in the test)

## How to Run Tests

```
mvn test
```

## Notes
- Update the path to `chromedriver` in `SampleSeleniumTest.java` if not in your system PATH.
