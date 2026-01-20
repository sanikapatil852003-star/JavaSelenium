package Assignment;

import org.openqa.selenium.chrome.ChromeDriver;

public class BigCartel {
	public static void main(String [] args) {
		
		//Open the browser
		ChromeDriver driver = new ChromeDriver();
		
		//Maximize the browser
		driver.manage().window().maximize();
		
		//Enter into BigCartelHomepage
		driver.get("https://www.bigcartel.com/");
		
		//Close the browser
		driver.close();
	}

}
