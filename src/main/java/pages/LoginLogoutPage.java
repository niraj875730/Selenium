package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class LoginLogoutPage {
	

    private WebDriver driver;

    //LOCATORS
    private By usernameField = By.name("username");
    private By passwordField = By.name("password");
    private By loginButton   = By.cssSelector("button[type='submit']");
    private By userMenu      = By.cssSelector("p.oxd-userdropdown-name");
    private By logoutLink    = By.cssSelector("a[href*='logout']");
    private By dashboard = By.xpath("//h6[normalize-space()='Dashboard']");
    private String dashboardText;

    //CONSTRUCTOR
    public LoginLogoutPage(WebDriver driver) {
        if(driver != null) {
        	this.driver = driver;
        }
        
    }

    //LOGIN method
    public String login(String url, String username, String password) {

        // Open login page
        driver.navigate().to(url);

        
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(passwordField).sendKeys(password);
        

        driver.findElement(loginButton).click();
        
        dashboardText=driver.findElement(dashboard).getText();
        
        return dashboardText;
    }

    	//LOGOUT method
    public void logout() {

        driver.findElement(userMenu).click();

        driver.findElement(logoutLink).click();
    }
}