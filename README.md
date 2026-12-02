# CEN 4072 SauceDemo Tests


A Java, Selenium WebDriver, TestNG, and Maven project for the Sauce Labs
[SauceDemo test store](https://www.saucedemo.com/). It has eight separate test
classes and five test methods per class. These are black-box functional browser
checks, including five end-to-end flows. The checkout is simulated and uses
public demo credentials and fictional customer data.

## Run the suite

Install JDK 17 or newer, Apache Maven, and a current Chrome browser. From the
folder containing `pom.xml`, run:

```text
java -version
mvn -v
mvn clean test
```

The suite runs in headless Chrome by default. Selenium Manager normally handles
ChromeDriver; if downloads are disabled, put a compatible ChromeDriver on PATH
or pass its absolute path via `-Dwebdriver.chrome.driver=...`. For Chromium at
a nonstandard location, also pass `-DchromeBinary=...`. The first Maven run
fetches dependencies. The tests need network access to the demo store.

For a visible run in Windows PowerShell:

```powershell
mvn clean test "-Dheadless=false"
```

For a shorter visible demo of two-item checkout:

```powershell
mvn test "-Dtest=EndToEndTests#buysItemsFromInventoryAndDetails" "-Dheadless=false"
```

Run the full suite afterward and show the actual output. Record a backup run
with your own narration. If the site is down or presents a verification
challenge, do not bypass it: use the backup recording, or use an approved
instance of the official demo with `-DbaseUrl=http://localhost:PORT/`.

## Verification

All 40 tests passed against a locally served copy of the official SauceDemo web build.

## Tour the code

- `src/test/resources/testng.xml`: lists the eight classes, executed in one suite.
- `pom.xml`: dependencies and Maven Surefire wiring. Maven starts TestNG;
  TestNG executes assertions; Selenium acts in the browser.
- `BrowserTest.java`: starts a fresh browser per test and records a screenshot on
  failure. Fresh sessions keep tests from depending on one another.
- `SauceDemo.java`: shared page actions and selectors for the sample site.
- `target/surefire-reports/`: XML and text results, plus TestNG HTML output when
  generated. Failure-only screenshots go to `target/failure-screenshots/`.

## Coverage and proposed split

| Draft cases | Class | Focus | Proposed owner |
|---|---|---|---|
| 01–05 | LoginTests | Valid login, required fields, rejected demo accounts | Karson |
| 06–10 | InventoryTests | Product cards and sorting | Karson |
| 11–15 | ProductDetailsTests | Item data and adding from details | Karson |
| 16–20 | CartTests | Empty cart, add, remove, continue shopping | Karson |
| 21–25 | CheckoutInformationTests | Required fields, valid form and cancellation | Suhaib |
| 26–30 | CheckoutOverviewTests | Items, price arithmetic and order summaries | Suhaib |
| 31–35 | OrderCompletionTests | Confirmation, home navigation and cart reset | Suhaib |
| 36–40 | EndToEndTests | Checkout outcomes across multiple pages | Suhaib |


References: [Sauce Labs sample application](https://github.com/saucelabs/sample-app-web);
[Apache Maven Surefire TestNG documentation](https://maven.apache.org/surefire/maven-surefire-plugin/examples/testng.html).
