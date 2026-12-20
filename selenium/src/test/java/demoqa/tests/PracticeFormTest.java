package demoqa.tests;

import static org.junit.jupiter.api.Assertions.assertTrue;

import demoqa.pages.PracticeFormPage;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class PracticeFormTest extends BaseTest {

    // Test the form with different student details and all supported genders.
    @ParameterizedTest(name = "Submit student {0} {1}")
    @CsvSource({
        "Ava, Santos, ava.santos@example.com, Female, 9123456789",
        "Noah, Reyes, noah.reyes@example.com, Male, 9234567890",
        "Alex, Cruz, alex.cruz@example.com, Other, 9345678901"
    })
    void submitStudentForm(
            String first,
            String last,
            String email,
            String gender,
            String mobile) {

        // Create a page object for this browser session and submit the test data.
        PracticeFormPage page = new PracticeFormPage(driver);

        page.open();

        String modal = page.submitStudent(
            first,
            last,
            email,
            gender,
            mobile
        );

        // Check the confirmation modal to make sure the form was submitted successfully.
        assertTrue(
            modal.contains(first + " " + last),
            "Student name should appear in confirmation modal"
        );

        // Check that the confirmation modal displays the email address.
        assertTrue(
            modal.contains(email),
            "Email should appear in confirmation modal"
        );

        // Check that the confirmation modal displays the selected gender.
        assertTrue(
            modal.contains(gender),
            "Gender should appear in confirmation modal"
        );

        // Check that the confirmation modal displays the mobile number.
        assertTrue(
            modal.contains(mobile),
            "Mobile number should appear in confirmation modal"
        );

        //         // Verify the submitted student details.
        // for (String expectedValue : new String[]{
        //     first + " " + last,
        //     email,
        //     gender,
        //     mobile
        // }) {
        //     assertTrue(
        //         modal.contains(expectedValue),
        //         expectedValue + " should appear in confirmation modal"
        //     );
        // }
    }
}
