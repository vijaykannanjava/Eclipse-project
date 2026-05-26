package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
	
	WebDriver driver;
	//constructor
	public CartPage(WebDriver driver) {
		this.driver= driver;
	}
	
	//locators
	By addproduct= By.id("checkout");
	By removeproduct= By.id("paper");
	By viewcart =By.xpath("//a[text()='viewcart']");
	
	//Actions
	
	public void clickaddproduct() {
		driver.findElement(addproduct).click();
	}
	public void clickremoveproduct() {
		driver.findElement(removeproduct).click();
	}
	public void clickviewcart() {
		driver.findElement(viewcart).click();
	}

}
