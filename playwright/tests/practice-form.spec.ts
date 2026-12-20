import { expect, test } from '@playwright/test';
import { PracticeFormPage, type Student } from '../pages/PracticeFormPage';

// Keep the data separate from the test so the same submission flow covers three students.
const students: Student[] = [
  {
    firstName: 'Ava',
    lastName: 'Santos',
    email: 'ava.santos@example.com',
    gender: 'Female',
    mobile: '9123456789',
  },
  {
    firstName: 'Liam',
    lastName: 'Reyes',
    email: 'liam.reyes@example.com',
    gender: 'Male',
    mobile: '9234567890',
  },
  {
    firstName: 'Mia',
    lastName: 'Cruz',
    email: 'mia.cruz@example.com',
    gender: 'Other',
    mobile: '9345678901',
  },
];

// Give each student a separate test result, making a failure easy to identify.
for (const student of students) {
  test(
    `submit practice form for ${student.firstName} ${student.lastName}`,
    async ({ page }) => {
      // Open the form and submit this student's details.
      const practiceForm = new PracticeFormPage(page);

      await practiceForm.open();

      const modal = await practiceForm.submitStudent(student);

      // Verify the submitted student details.
      expect(modal).toContain(`${student.firstName} ${student.lastName}`);
      expect(modal).toContain(student.email);
      expect(modal).toContain(student.gender);
      expect(modal).toContain(student.mobile);
    }
  );
}
