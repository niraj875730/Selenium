package testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import browserdriver.BrowserDriver;
import pages.JobCategoryPage;
import pages.LocationPage;
import pages.LoginLogoutPage;
import pages.SkillPage;
import utils.ReadConfig;
import utils.Screenshot;


public class TestHRM extends BrowserDriver {

	ReadConfig readConfig;
	LoginLogoutPage login;
	JobCategoryPage job;
	LocationPage location;
	SkillPage skill;

	// Launch Application
	@BeforeClass
	public void setUP() {
		readConfig = new ReadConfig();
		String browserName = readConfig.get("browser");
		if (browserName.equalsIgnoreCase("chrome")) {
			launchChromeBrowser();
		} else if (browserName.equalsIgnoreCase("edge")) {
			launchEdgeBrowser();
		}
		
		login = new LoginLogoutPage(driver);
		job = new JobCategoryPage(driver);
		location = new LocationPage(driver);
		skill = new SkillPage(driver);
	}
	
	// 1 Login Test
	@Test(priority = 0)
	public void loginTest() {
			
		//Login
		String actDash = login.login(readConfig.get("baseUrl") + readConfig.get("loginUrl"), readConfig.get("username"),
				readConfig.get("password"));

		String expectedDashboard = "Dashboard";
		
			//asssert
			Assert.assertEquals(actDash, expectedDashboard);
			//screenshot
			Screenshot.takeLoginScreenshot(driver, "LoginSuccess");
			//report
			Reporter.log("Login success");

	}
	

	
	public void signin() {
		Actions action=new Actions(driver);
		WebElement element=driver.findElement(By.xpath("//*[@id='gb']/div[3]/a"));
		action.contextClick(element);
	}
	// 2 Job Category Test
	@Test(priority = 1, dependsOnMethods = "loginTest")
	public void jobCategoryTest() {

		driver.navigate().to(readConfig.get("baseUrl") + readConfig.get("jobCategoryUrl"));
		job.addJobCategory("Selenium Engineer");
		job.deleteJobCategory("Selenium Engineer");
	}
	
	

	// 3 Location Test
	@Test(priority = 2, dependsOnMethods = "loginTest")
	public void locationTest() {

		driver.navigate().to(readConfig.get("baseUrl") + readConfig.get("locationUrl"));
		location.addLocation("Test Location Motipur", "Motipur", "India");
		location.deleteLocation("Test Location Motipur");
	}
	
	
	

	// 4 Skill Test and Logout
	@Test(priority = 3, dependsOnMethods = "loginTest")
	public void skillAndLogoutTest() {

		driver.navigate().to(readConfig.get("baseUrl") + readConfig.get("skillUrl"));
		skill.addSkill("Java Selenium Demo", "Skill added by Selenium");
		skill.deleteSkill("Java Selenium Demo");
		
			//logout
		login.logout();
	}
	
	

	@AfterClass
	public void tearDown() {
		driver.quit();
	}
}