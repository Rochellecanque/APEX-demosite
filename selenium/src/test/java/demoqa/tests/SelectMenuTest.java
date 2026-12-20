package demoqa.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import demoqa.pages.SelectMenuPage;
import org.junit.jupiter.api.Test;

class SelectMenuTest extends BaseTest {

    @Test
    void selectValueFromEachDropdownType() {
        // Test each dropdown type, then verify the selected values.
        SelectMenuPage page = new SelectMenuPage(driver);

        page.open();
        page.chooseValues();

        // Check the old style dropdown shows Yellow.
        assertEquals(
            "Yellow",
            page.getOldSelectValue(),
            "Yellow should be selected"
        );

        // Check the title dropdown shows Ms.
        assertTrue(
            page.getSelectOneValue().contains("Ms."),
            "Ms. should be selected"
        );

        // Check the group dropdown shows Group 1, option 2.
        assertTrue(
            page.getGroupValue().contains("Group 1, option 2"),
            "Group 1, option 2 should be selected"
        );

        // Check both selected colors are shown.
        assertEquals(
            List.of("Black", "Red"),
            page.getSelectedColors(),
            "Black and Red should be selected"
        );

        // Check the car dropdown contains exactly Volvo and Opel.
        assertEquals(
            List.of("Volvo", "Opel"),
            page.getSelectedCars(),
            "Only Volvo and Opel should be selected"
        );
    }
}
