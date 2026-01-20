package PopUp;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AvoidNotificationPopUp {
	public static void main(String[] args) {
		
		//Create Object for ChromeOptions
		ChromeOptions options = new ChromeOptions();
		
		//Add particular command to the ChromeOptions
		options.addArguments("--disable-notifications");
		
		//Pass the ChromeOptions object reference to the driver
		WebDriver driver = new ChromeDriver(options);
		
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");
	}

}
