package baseclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import page.Loginpage;

public class Utility {
	
	public static  WebDriver driver;
	
public static void browserlaunch() {
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	
}	
public static void loadurl(String url) {
	driver.get(url);
	
}
// to get driver
//public static WebDriver getdriver() {
	
	//return driver;
//}

public static void quit() {
driver.close();

}

	

}
