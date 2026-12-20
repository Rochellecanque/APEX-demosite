import { expect, test } from '@playwright/test';
import { SelectMenuPage } from '../pages/SelectMenuPage';

// Check the selected values in each dropdown.
test('select values from each Select Menu control type', async ({ page }) => {
  const menu = new SelectMenuPage(page);

  await menu.open();

  const actualValues = await menu.chooseValues();

  // Verify the selected values in each dropdown.
  expect(actualValues.oldSelect).toBe('Purple');
  expect(actualValues.selectOne).toContain('Prof.');
  expect(actualValues.groupValue).toContain('Group 1, option 1');
  expect(actualValues.colors).toEqual(['Green', 'Blue']);
  expect(actualValues.cars).toEqual(['Saab', 'Audi']);
});