package demoqa.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import demoqa.pages.WebTablesPage;
import org.junit.jupiter.api.Test;

class WebTablesTest extends BaseTest {

    @Test
    void editRecordAndVerifySavedValues() {
        // Start with Cierra's existing email so the page object can target the correct row.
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

        // Read the row back using its new email to confirm the edit was saved.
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
