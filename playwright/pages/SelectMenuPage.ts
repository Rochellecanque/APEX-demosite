import { Page } from '@playwright/test';

export class SelectMenuPage {

  constructor(private readonly page: Page) {}

  // Open the page that has the dropdown examples.
  async open(): Promise<void> {
    await this.page.goto('/select-menu');
  }

  // Choose an option from each dropdown and return the selected values.
  async chooseValues(): Promise<{
    oldSelect: string;
    selectOne: string;
    groupValue: string;
    colors: string[];
    cars: string[];
  }> {
    // Use selectOption for this select instead of opening it like a custom menu.
    await this.page.locator('#oldSelectMenu').selectOption({ label: 'Purple' });

    // The title control is a custom menu, so this opens it before choosing the visible option.
    await this.page.locator('#selectOne').click();
    await this.page.getByText('Prof.', { exact: true }).click();

    // Open the grouped menu before selecting the option by its displayed text.
    await this.page.locator('#withOptGroup').click();
    await this.page.getByText('Group 1, option 1', { exact: true }).click();

    // Select each custom multi-select value separately because choosing one closes the menu.
    const multiSelect = this.page.locator('#react-select-4-input');

    await multiSelect.click();

    const listbox = this.page.getByRole('listbox');

    await listbox.getByRole('option', {
      name: 'Green',
      exact: true
    }).click();

    // Open the list again to choose another color.
    await multiSelect.click();

    await listbox.getByRole('option', {
      name: 'Blue',
      exact: true
    }).click();

    // Multi-select controls accept several values in one selectOption call.
    await this.page.locator('#cars').selectOption(['saab', 'audi']);

    // Return the visible selections so the test can verify every control from one result.
    return {
      oldSelect: await this.page.locator('#oldSelectMenu option:checked').innerText(),
      selectOne: await this.page.locator('#selectOne').innerText(),
      groupValue: await this.page.locator('#withOptGroup').innerText(),
      colors: await this.page.locator('[aria-label^="Remove "]').evaluateAll(
        elements => elements.map(element =>
          element.getAttribute('aria-label')!.replace('Remove ', '')
        )
      ),
      cars: await this.page.locator('#cars option:checked').allTextContents()
    };
  }
}
