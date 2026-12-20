package demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PracticeFormPage extends BasePage {

    public PracticeFormPage(WebDriver driver) {
        super(driver);
    }

    // Open the student registration form.
    public void open() {
        open("/automation-practice-form");
    }

    // Fill in the student's details, submit the form, and return its confirmation text.
    public String submitStudent(
            String first,
            String last,
            String email,
            String gender,
            String mobile) {

        // Enter the student's name and email address.
        driver.findElement(By.id("firstName")).sendKeys(first);
        driver.findElement(By.id("lastName")).sendKeys(last);
        driver.findElement(By.id("userEmail")).sendKeys(email);

        // Convert the readable gender name to the matching radio label used by the form.
        String genderId = switch (gender) {
            case "Male" -> "gender-radio-1";
            case "Female" -> "gender-radio-2";
            case "Other" -> "gender-radio-3";
            default -> throw new IllegalArgumentException(
                "Invalid gender: " + gender
            );
        };

        driver.findElement(
            By.cssSelector("label[for='" + genderId + "']")
        ).click();

        // Enter the student's mobile number.
        driver.findElement(By.id("userNumber")).sendKeys(mobile);

        // Hide the footer and ad banner so they don't block the Submit button.
        ((JavascriptExecutor) driver).executeScript(
            "document.querySelectorAll('footer, .fixedban').forEach(" +
            "element => element.style.display = 'none');"
        );

        // Scroll to the Submit button before clicking it.
        WebElement submitButton = driver.findElement(By.id("submit"));

        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({block: 'center'});",
            submitButton
        );

        // Wait until Submit is clickable before clicking it.
        wait.until(
            ExpectedConditions.elementToBeClickable(submitButton)
        ).click();

        // Return the modal text so the test can assert the submitted details.
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".modal-content")
            )
        ).getText();
    }
}
