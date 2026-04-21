package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class JobCategoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

       //LOCATORS

    private By addButton        = By.cssSelector("button.oxd-button--secondary");
    private By nameInputField  = By.cssSelector("form input.oxd-input");
    private By saveButton      = By.cssSelector("button[type='submit']");
    private By tableRows       = By.cssSelector("div.oxd-table-body > div.oxd-table-card");
    private By rowNameCell     = By.cssSelector("div.oxd-table-cell:nth-child(2)");
    private By deleteIcon      = By.xpath(".//i[contains(@class,'bi-trash')]");
    private By confirmDelete   = By.cssSelector("button.oxd-button--label-danger");


    //CONSTRUCTOR

    public JobCategoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }
    
    

    //ADD  JOB CATEGORY
    public void addJobCategory(String name) {

        // Click Add button
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();

        // Enter Job Category name
        WebElement nameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(nameInputField));
        nameInput.sendKeys(name);

        // Click Save
        driver.findElement(saveButton).click();
    }
    
    

    
    // DELETE JOB CATEGORY
    public void deleteJobCategory(String categoryName) {

        // Wait table

    	wait.until(ExpectedConditions.visibilityOfElementLocated(tableRows));

        List<WebElement> rows = driver.findElements(tableRows);

        for (WebElement row : rows) {

            String name = row.findElement(rowNameCell).getText().trim();

            if (name.equalsIgnoreCase(categoryName)) {

                // Hover row to reveal delete icon
                new Actions(driver).moveToElement(row).perform();

                // Click delete icn
                row.findElement(deleteIcon).click();

                // Confirm delete
                wait.until(ExpectedConditions.elementToBeClickable(confirmDelete)).click();
                return;
            }
        }

        throw new RuntimeException("Job Category not found: " + categoryName);
    }
}