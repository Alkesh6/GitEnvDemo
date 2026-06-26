// Without POM

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login {
	
	// Adding Login functionality for Git Commit
	WebDriver driver;
	
	By username = By.id("username");
	By password = By.id("password");
	By submitBtn = By.id("submit");
	By errMsg = By.id("error");
	
	public Login(WebDriver driver) {
		this.driver = driver;
	}
	
	public void getUsername(String user) {
		driver.findElement(username).sendKeys(user);
	}
	
	public void enterPassword(String pass) {
        driver.findElement(password).sendKeys(pass);
    }
	
	public void clickSubmit() {
		driver.findElement(submitBtn).click();
	}
	
	public String getErr() {
		return driver.findElement(errMsg).getText();
	}
	
	public void Login(String user1,String pass1) {
		getUsername(user1);
		enterPassword(pass1);
		clickSubmit();
	}
}
