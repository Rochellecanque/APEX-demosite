package demoqa.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class WebTablesPage extends BasePage {

    public WebTablesPage(WebDriver driver) {
        super(driver);
    }

    // Open the page that contains the records table.
    public void open() {
        open("/webtables");
    }

    // Find a record by its current email, update the details, and save it.
    public void editRecord(
            String originalEmail,
            String updatedEmail,
            String firstName,
            String lastName,
            String age,
            String salary,
            String department) {

        // Locate the original record using its email.
        By rowLocator = By.xpath(
            "//tr[td[normalize-space()='%s']]".formatted(originalEmail)
        );

        WebElement row = wait.until(
            ExpectedConditions.visibilityOfElementLocated(rowLocator)
        );

        // Click Edit inside the matching row.
        row.findElement(By.cssSelector("[title='Edit']")).click();

        // Wait for the edit form to appear before changing its fields.
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("firstName")
            )
        );

        // Update the record fields.
        set("firstName", firstName);
        set("lastName", lastName);
        set("userEmail", updatedEmail);
        set("age", age);
        set("salary", salary);
        set("department", department);

        // Scroll to Submit and click.
        WebElement submitButton = driver.findElement(By.id("submit"));

        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({block: 'center'});",
            submitButton
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(submitButton)
        ).click();

        // Wait until the updated email appears in the table.
        By updatedRowLocator = By.xpath(
            "//tr[td[normalize-space()='%s']]".formatted(updatedEmail)
        );

        // Wait for the saved record to appear with its new email.
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(updatedRowLocator)
        );
    }

    // Retrieve the displayed values from the matching record.
    public List<String> getRecordValues(String email) {
        By rowLocator = By.xpath(
            "//tr[td[normalize-space()='%s']]".formatted(email)
        );

        WebElement row = wait.until(
            ExpectedConditions.visibilityOfElementLocated(rowLocator)
        );

        // Get the six record fields, excluding the Actions column.
        return row.findElements(By.cssSelector("td"))
            .stream()
            .limit(6)
            .map(WebElement::getText)
            .toList();
    }

    private void set(String id, String value) {
        // Clear the old value before entering the replacement.
        WebElement field = driver.findElement(By.id(id));
        field.clear();
        field.sendKeys(value);
    }
}
