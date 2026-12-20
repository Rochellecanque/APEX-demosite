package demoqa.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import demoqa.pages.WebTablesPage;
import org.junit.jupiter.api.Test;

class WebTablesTest extends BaseTest {

    @Test
    void editRecordAndVerifySavedValues() {
        // Open the table and update Cierra's record.
        WebTablesPage page = new WebTablesPage(driver);
        page.open();

        page.editRecord(
            "cierra@example.com",
            "cierra@yahoo.com",
            "Cierra",
            "Vega-Updated",
            "40",
            "120000",
            "QA Engineering"
        );

        // Get the record again using the updated email address.
        List<String> actualValues = page.getRecordValues(
            "cierra@yahoo.com"
        );

        // Expected values after updating the record.
        List<String> expectedValues = List.of(
            "Cierra",
            "Vega-Updated",
            "40",
            "cierra@yahoo.com",
            "120000",
            "QA Engineering"
        );

        // Check that the updated values are correct.
        assertEquals(
            expectedValues,
            actualValues,
            "Updated record should contain the expected values"
        );
    }
}
