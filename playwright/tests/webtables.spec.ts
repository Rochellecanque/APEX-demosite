import { expect, test } from '@playwright/test';
import { WebTablesPage } from '../pages/WebTablesPage';

// Use the email to locate Cierra's existing row, then verify the edited values from the table.
test('edit a web table record and verify saved values', async ({ page }) => {
  const tables = new WebTablesPage(page);

  // Open the table before finding and editing the record.
  await tables.open();

  const email = 'cierra@example.com';

  const updated = {
    firstName: 'Cierra Playwright',
    lastName: 'Vega-Updated',
    email: 'cierra@yahoo.com',
    age: '40',
    salary: '120000',
    department: 'QA Engineering',
  };

  await tables.editRecord(email, updated);

  const actualValues = await tables.getRecordValues(updated.email);

  // Expected values after updating the record.
  const expectedValues = [
    updated.firstName,
    updated.lastName,
    updated.age,
    updated.email,
    updated.salary,
    updated.department,
  ];

  // Check that the updated values are correct.
  expect(actualValues).toEqual(expectedValues);
});
