package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	
	WebDriver driver;
	//constructor
	public  LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	//locators(Object repo)
	By un=By.id("Username");
	By pw=By.id("password");
	By lb=By.id("loginbtn");
	
	//`
	
	public void EnterUsername(String user) {
		driver.findElement(un).sendKeys("user");
	}
	public void EnterPassword(String pass) {
		driver.findElement(pw).sendKeys("pass");

	}
	public void clickLoginbtn() {
		driver.findElement(lb).click();
	}
	
	

}
