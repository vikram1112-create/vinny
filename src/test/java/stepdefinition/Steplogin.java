package stepdefinition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import baseclass.Utility;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import page.Loginpage;
import baseclass.Utility;;
public class Steplogin extends Utility {

	public static Loginpage lp ;
	
	@Given("user is in loginpage")
	public void user_is_in_loginpage() {
				
	browserlaunch();
    loadurl("https://www.saucedemo.com/v1/");
     lp = new Loginpage(driver);
	}
	
	@When("user enter username")
	public void user_enter_username() {
	lp.enterusername("standard_user");
	    
	}
	@When("user enter password")
	public void user_enter_password() {
	lp.enterpassword("secret_sauce");
	    
	}
	@When("user click loginbutton")
	public void user_click_loginbutton() {
	 lp.clickloginbtn();
	}
	@Then("validate loginpage sucessfully launched")
	public void validate_loginpage_sucessfully_launched() {
	 quit();
	}


}
