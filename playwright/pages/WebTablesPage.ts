import { expect, Locator, Page } from '@playwright/test';

export class WebTablesPage {
  private readonly rows: Locator;

  constructor(private readonly page: Page) {
    this.rows = page.getByRole('row');
  }

  // Wait for the table heading to appear before proceeding.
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
    // Email identifies the record even if its name or other editable fields change.
    const row = this.rows.filter({ hasText: email });

    await expect(row).toHaveCount(1);

    // Open the edit form.
    await row.locator('[title="Edit"]').click();

    // Wait for the form field before typing so the edit dialog is ready.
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

    // The form closing confirms the save action finished before the test reads the row.
    await expect(this.page.locator('#firstName')).toBeHidden();
  }

  // Find the record again by email to verify the values stored in the table.
  async getRecordValues(email: string): Promise<string[]> {
    const row = this.rows.filter({ hasText: email });

    await expect(row).toHaveCount(1);

    const cells = await row.getByRole('cell').allTextContents();

    // Ignore the final Actions cell because it contains buttons, not record data.
    return cells.slice(0, 6);
  }
}
