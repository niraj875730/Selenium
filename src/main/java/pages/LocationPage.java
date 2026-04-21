package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LocationPage {

    private WebDriver driver;
    private WebDriverWait wait;

    //locators

    private By addButton        = By.cssSelector("div.orangehrm-header-container button.oxd-button--secondary");
    private By formContainer    = By.cssSelector("form.oxd-form");
    private By countryDropdown  = By.cssSelector("div.oxd-select-wrapper div.oxd-select-text");
    private By saveButton       = By.cssSelector("button[type='submit']");

//    private By tableBody        = By.cssSelector("div.oxd-table-body");
    private By tableRows        = By.cssSelector("div.oxd-table-body > div.oxd-table-card");
    private By rowNameCell      = By.cssSelector("div.oxd-table-cell:nth-child(2)");

    private By confirmDeleteBtn = By.cssSelector("div.orangehrm-modal-footer button.oxd-button--label-danger");
    
    // CONSTRUCTOR

    public LocationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }

    // ADD LOCATION

    public void addLocation(String name, String city, String country) {

        // Click Add
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();

        // Wait for form
        WebElement form = wait.until(
                ExpectedConditions.visibilityOfElementLocated(formContainer));

        // Name field
        WebElement nameInput = findInputByLabel(form, "name", "Name");
//        nameInput.clear();
        nameInput.sendKeys(name);

        // City field
        WebElement cityInput = findInputByLabel(form, "city", "City");
//        cityInput.clear();
        cityInput.sendKeys(city);

        // Country dropdown
        form.findElement(countryDropdown).click();

        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@role='listbox']//span[normalize-space()='" + country + "']")));
        option.click();

        // Save
        form.findElement(saveButton).click();

    }

    // DELETE LOCATION

    public void deleteLocation(String locationName) {

    	wait.until(ExpectedConditions.visibilityOfElementLocated(tableRows));

        List<WebElement> rows = driver.findElements(tableRows);

        for (WebElement row : rows) {

            String nameText = row.findElement(rowNameCell).getText().trim();

            if (nameText.equalsIgnoreCase(locationName)) {
            	
            	//delete
                 row.findElement(By.xpath(".//button[.//i[contains(@class,'bi-trash')]]")).click();

                // Confirm delete
                wait.until(ExpectedConditions.elementToBeClickable(confirmDeleteBtn)).click();
                return;
            }
        }

        throw new RuntimeException("Location not found: " + locationName);
    }

    //HELPER

    private WebElement findInputByLabel(WebElement scope, String nameAttr, String labelText) {

            return scope.findElement(By.xpath(
                    ".//label[normalize-space()='" + labelText + "']" +
                    "/ancestor::div[contains(@class,'oxd-input-group')]//input"));
    }
}