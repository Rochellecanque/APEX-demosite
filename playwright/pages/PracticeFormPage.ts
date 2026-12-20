import { expect, Page } from '@playwright/test';

export type Student = {
  firstName: string;
  lastName: string;
  email: string;
  gender: 'Male' | 'Female' | 'Other';
  mobile: string;
};

export class PracticeFormPage {

  constructor(private readonly page: Page) {}

  // Open the student registration form.
  async open(): Promise<void> {
    await this.page.goto('/automation-practice-form');
  }

  // Fill in and submit one student's details.
  async submitStudent(student: Student): Promise<string> {
    // Match the selected gender to the radio button on the page.
    const genderRadio = {
      Male: 1,
      Female: 2,
      Other: 3,
    };

    // Enter the student's name and email.
    await this.page.locator('#firstName').fill(student.firstName);
    await this.page.locator('#lastName').fill(student.lastName);
    await this.page.locator('#userEmail').fill(student.email);

    // Select the gender.
    await this.page
      .locator(`label[for="gender-radio-${genderRadio[student.gender]}"]`)
      .click();

    // Enter the mobile number and submit the form.
    await this.page.locator('#userNumber').fill(student.mobile);
    await this.page.locator('#submit').click();

    // Wait for the confirmation modal and return its text.
    const dialog = this.page.locator('.modal-content');

    await expect(dialog).toBeVisible();

    return await dialog.innerText();
  }
}