# DemoQA Automation Suite

This repository contains two implementations of the same browser automation scenarios:

- `playwright/` - Playwright Test with TypeScript and page objects
- `selenium/` - Selenium WebDriver with Java, Maven, JUnit 5, and page objects

See [TEST_CASES.md](TEST_CASES.md) for the scenarios, data sets, and expected results covered by each implementation.

Both implementations cover:

- **Web Tables:** edit a record and verify the saved values
- **Practice Form:** submit student details using multiple data sets
- **Select Menu:** choose values from each dropdown type

The tests use the web application form [demoqa.com](https://demoqa.com).

## Prerequisites

- Node.js 18 or later and npm, for Playwright
- Java 17 or later and Maven, for Selenium
- Google Chrome, for Selenium

Check the installed tools with:

```bash
node --version
npm --version
java --version
mvn --version
```

## Playwright (TypeScript)

From the repository root, install the project dependencies and Chromium:

```bash
cd playwright
npm ci
npx playwright install chromium
```

Run all Playwright tests:

```bash
npm test
```

Run with a visible browser:

```bash
npm run test:headed
```

Run one test file:

```bash
npx playwright test tests/practice-form.spec.ts
npx playwright test tests/select-menu.spec.ts
npx playwright test tests/webtables.spec.ts
```

Results and artifacts are written under `playwright/test-results/`.

## Selenium (Java)

From the repository root, run the Maven test suite:

```bash
cd selenium
mvn test
```

Selenium Manager resolves a compatible ChromeDriver. Chrome must be installed. By default, Chrome runs visibly. To run headless:

Bash:

```bash
HEADLESS=true mvn test
```

Run one Selenium test class:

```bash
mvn -Dtest=PracticeFormTest test
mvn -Dtest=SelectMenuTest test
mvn -Dtest=WebTablesTest test
```

Reports are written under `selenium/target/surefire-reports/`.

## Project Layout

```text
playwright/
  pages/       Page objects
  tests/       Playwright test specs
  playwright.config.ts
  tsconfig.json
  package.json

selenium/
  src/test/java/demoqa/pages/  Page objects
  src/test/java/demoqa/tests/  JUnit tests and browser setup
  pom.xml
```
