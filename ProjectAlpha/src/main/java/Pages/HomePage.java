package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
	
	
	WebDriver driver;
	//constructor
	public HomePage(WebDriver driver) {
		this.driver=driver;		
	}
	//locators
	By pro= By.id("profile");
	By logout= By.id("logout");
	
	//Actions
	
	public void ClickProfile() {
		driver.findElement(pro).click();
	}
	public void ClickLogout() {
		driver.findElement(logout).click();
	}

}
