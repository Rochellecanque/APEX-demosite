package demoqa.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class SelectMenuPage extends BasePage {

    public SelectMenuPage(WebDriver driver) {
        super(driver);
    }

    // Open the page that contains all the dropdown examples.
    public void open() {
        open("/select-menu");
    }

    public void chooseValues() {

       // Use Select to choose an option from the dropdown.
        Select oldSelect = new Select(
            driver.findElement(By.id("oldSelectMenu"))
        );

        oldSelect.selectByVisibleText("Yellow");

        // This custom dropdown needs a click to open it before its option can be selected.
        WebElement selectOne = driver.findElement(
            By.id("selectOne")
        );

        selectOne.click();

        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@id='selectOne']//*[normalize-space()='Ms.']")
            )
        ).click();

        // Select Group 1, option 2 from the Select Value dropdown.
        WebElement groupDropdown = driver.findElement(
            By.id("withOptGroup")
        );

        groupDropdown.click();

        // Wait for the custom menu option to become clickable before selecting it.
        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//*[normalize-space()='Group 1, option 2']")
            )
        ).click();

        // This custom multi-select closes after each choice, so reopen it for the second color.
        WebElement multiInput = driver.findElement(
            By.id("react-select-4-input")
        );

        multiInput.click();

        // Wait for the listbox after opening the custom control before looking for options.
        By multiListbox = By.id("react-select-4-listbox");

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(multiListbox)
        );

        // Select Black.
        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath(
                    "//*[@id='react-select-4-listbox']//*[normalize-space()='Black']"
                )
            )
        ).click();

        // Reopen the dropdown and select Red.
        multiInput = driver.findElement(
            By.id("react-select-4-input")
        );

        multiInput.click();

        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath(
                    "//*[@id='react-select-4-listbox']//*[normalize-space()='Red']"
                )
            )
        ).click();

        // Select Volvo and Opel in the standard multi-select dropdown.
        Select cars = new Select(
            driver.findElement(By.id("cars"))
        );

        cars.selectByValue("volvo");
        cars.selectByValue("opel");
    }

    // Get the selected value from the Old Style Select dropdown.
    public String getOldSelectValue() {
        Select oldSelect = new Select(
            driver.findElement(By.id("oldSelectMenu"))
        );

        return oldSelect.getFirstSelectedOption().getText();
    }

    // Get the selected value from the Title dropdown.
    public String getSelectOneValue() {
        return driver.findElement(By.id("selectOne")).getText();
    }

    // Get the selected value from the group dropdown.
    public String getGroupValue() {
        return driver.findElement(By.id("withOptGroup")).getText();
    }

    // Get selected values from the Multi Select dropdown.
    public List<String> getSelectedColors() {
        // Get the selected labels from this dropdown only.
        WebElement multiSelect = driver.findElement(
            By.xpath(
                "//input[@id='react-select-4-input']" +
                "/ancestor::div[contains(@class,'css-b62m3t-container')]"
            )
        );

        // Get the selected colors from the remove buttons' labels.
        return List.of(
            multiSelect.findElement(
                By.cssSelector("[aria-label='Remove Black']")
            ).getAttribute("aria-label").replace("Remove ", ""),
            multiSelect.findElement(
                By.cssSelector("[aria-label='Remove Red']")
            ).getAttribute("aria-label").replace("Remove ", "")
        );
    }

    // Get selected values from the multi-select.
    public List<String> getSelectedCars() {
        Select cars = new Select(
            driver.findElement(By.id("cars"))
        );

        // Read every selected option so the test can compare the complete selection.
        return cars.getAllSelectedOptions()
            .stream()
            .map(WebElement::getText)
            .toList();
    }
}
