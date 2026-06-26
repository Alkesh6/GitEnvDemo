import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import Login;

public class LoginTest {

	
	 @Test
	    public void invalidLogin() {

	        WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();

	        driver.get("https://practicetestautomation.com/practice-test-login/");

	        Login loginPage = new Login(driver);

	        loginPage.Login("student", "wrongpassword");

	        System.out.println(
	                "Error Message : "
	                + loginPage.getErr());

	        driver.quit();
	    }
}
