# Test Cases

This document describes the scenarios covered by the Playwright and Selenium suites. Both suites cover the same DemoQA features, but some selected values and update data differ between implementations.

## TC-01: Submit the Practice Form with multiple students

**Page:** `/automation-practice-form` | **Playwright:** `playwright/tests/practice-form.spec.ts` | **Selenium:** `selenium/src/test/java/demoqa/tests/PracticeFormTest.java`

### Steps

1. Open the Practice Form.
2. Enter the student's first name, last name, email, gender, and mobile number.
3. Submit the form.
4. Check the confirmation for the submitted details.

### Data sets

| Student | Email | Gender | Mobile |
|---|---|---|---|
| Ava Santos | ava.santos@example.com | Female | 9123456789 |
| Liam Reyes | liam.reyes@example.com | Male | 9234567890 |
| Mia Cruz | mia.cruz@example.com | Other | 9345678901 |

**Expected result:** The confirmation displays the student's full name, email, gender, and mobile number.

## TC-02: Edit and verify a Web Tables record

**Page:** `/webtables` | **Playwright:** `playwright/tests/webtables.spec.ts` | **Selenium:** `selenium/src/test/java/demoqa/tests/WebTablesTest.java`

### Steps

1. Open Web Tables and find the Cierra record by its current email.
2. Open the edit form and update the listed fields.
3. Save the record.
4. Read the saved row and compare its values with the expected values.

### Expected values

| Field | Playwright | Selenium |
|---|---|---|
| First name | Cierra Playwright | Cierra |
| Last name | Vega-Updated | Vega-Updated |
| Age | 40 | 40 |
| Email | cierra@yahoo.com | cierra@yahoo.com |
| Salary | 120000 | 120000 |
| Department | QA Engineering | QA Engineering |

**Expected result:** The saved row displays the expected values in the corresponding columns.

## TC-03: Select values from each Select Menu control

**Page:** `/select-menu` | **Playwright:** `playwright/tests/select-menu.spec.ts` | **Selenium:** `selenium/src/test/java/demoqa/tests/SelectMenuTest.java`

### Steps and expected selections

| Playwright | Selenium |
|---|---|
| Purple | Yellow |
| Prof. | Ms. |
| Group 1, option 1 | Group 1, option 2 |
| Green and Blue | Black and Red |
| Saab and Audi | Volvo and Opel |

**Expected result:** Each dropdown shows the selected option(s).
