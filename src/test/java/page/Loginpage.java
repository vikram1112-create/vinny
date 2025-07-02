package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import baseclass.Utility;
import stepdefinition.Steplogin;

public class Loginpage extends Steplogin {
	
	
	public   WebDriver driver;
	private By username=By.xpath("//input[@id='user-name']");

	private By password = By.id("password");

	private By loginbtn = By.id("login-button");
	
	
	
	public Loginpage (WebDriver driver) {
	this.driver = driver;
	
	}

	public  void enterusername(String user) {
		driver.findElement(username).sendKeys(user);
	}

	public void enterpassword(String pass) {

		driver.findElement(password).sendKeys(pass);
	}

	public void clickloginbtn() {
		driver.findElement(loginbtn).click();

	}

	

}
