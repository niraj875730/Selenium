package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SkillPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Add Skill
    private By addButton =By.cssSelector("div.orangehrm-header-container button.oxd-button--secondary");
    private By skillSet=By.cssSelector("input.oxd-input--active:not([placeholder='Search']");
    private By descripInput=By.cssSelector(".oxd-textarea");
    private By saveButton =By.cssSelector("button[type='submit']");

    // Table
    private By tableRows =By.cssSelector("div.oxd-table-body > div.oxd-table-card");

    private By rowNameCell =By.cssSelector("div.oxd-table-cell:nth-child(2)");

    private By deleteButtonInRow = By.xpath(".//button[.//i[contains(@class,'bi-trash')]]");

    private By confirmDeleteButton = By.cssSelector("div.orangehrm-modal-footer button.oxd-button--label-danger");
    
    // CONSTRUCTOR 

    public SkillPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ADD SKILL

    public void addSkill(String name, String description) {

        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
        
        
        WebElement nameInput=wait.until(
                ExpectedConditions.visibilityOfElementLocated(skillSet));
        
        nameInput.clear();
        nameInput.sendKeys(name);
        
        WebElement descInput=wait.until(
                ExpectedConditions.visibilityOfElementLocated(descripInput));

       
        descInput.clear();
        descInput.sendKeys(description);

        driver.findElement(saveButton).click();
    }

    //DELETE SKILL

    public void deleteSkill(String skillName) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(tableRows));

        List<WebElement> rows = driver.findElements(tableRows);

        for (WebElement row : rows) {

            String nameText = row.findElement(rowNameCell).getText().trim();

            if (nameText.equalsIgnoreCase(skillName)) {

                WebElement deleteBtn =row.findElement(deleteButtonInRow);
                deleteBtn.click();

                wait.until(ExpectedConditions.elementToBeClickable(confirmDeleteButton)).click();

                return;
            }
        }

        throw new RuntimeException("Skill not found: " + skillName);
    }
}
