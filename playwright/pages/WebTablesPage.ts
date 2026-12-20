import { expect, Locator, Page } from '@playwright/test';

export class WebTablesPage {
  private readonly rows: Locator;

  constructor(private readonly page: Page) {
    this.rows = page.getByRole('row');
  }

  // Open the table and wait for the heading to appear.
  async open(): Promise<void> {
    await this.page.goto('/webtables');

    await expect(
      this.page.getByRole('heading', { name: 'Web Tables' })
    ).toBeVisible();
  }

  async editRecord(
    email: string,
    updated: {
      firstName: string;
      lastName: string;
      email: string;
      age: string;
      salary: string;
      department: string;
    }
  ): Promise<void> {
    // Find the row with the target email address.
    const row = this.rows.filter({ hasText: email });

    await expect(row).toHaveCount(1);

    // Open the edit form.
    await row.locator('[title="Edit"]').click();

    // Wait for the edit form to display before filling it in.
    await expect(this.page.locator('#firstName')).toBeVisible();

    // Update the record fields.
    await this.page.locator('#firstName').fill(updated.firstName);
    await this.page.locator('#lastName').fill(updated.lastName);
    await this.page.locator('#userEmail').fill(updated.email);
    await this.page.locator('#age').fill(updated.age);
    await this.page.locator('#salary').fill(updated.salary);
    await this.page.locator('#department').fill(updated.department);

    // Save changes.
    await this.page.locator('#submit').click();

    // Confirm the form closed after saving.
    await expect(this.page.locator('#firstName')).toBeHidden();
  }

  // Retrieve the saved values from the matching record.
  async getRecordValues(email: string): Promise<string[]> {
    const row = this.rows.filter({ hasText: email });

    await expect(row).toHaveCount(1);

    const cells = await row.getByRole('cell').allTextContents();

    // Get the six record fields, excluding the Actions column.
    return cells.slice(0, 6);
  }
}