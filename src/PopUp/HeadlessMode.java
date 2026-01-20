package PopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HeadlessMode {
	public static void main(String[] args) throws Exception {
		
		String register_url = "https://demowebshop.tricentis.com/register";
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		//For Headless we use command--> {--headless}
		ChromeDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.className("ico-register")).click();
		Thread.sleep(1000);
		String actual_url= driver.getCurrentUrl();
		if(register_url.equals(actual_url)) {
			System.out.println("Successfully Entered into the Register Page And TestCase is Pass");
		}
		else {
			driver.close();
			throw new Exception("Enter into Register Page is Unsuccessful And TestCase is Fail");
		}
		driver.close();
	}

}
