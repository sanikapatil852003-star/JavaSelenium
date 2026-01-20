package Assignment;

import org.openqa.selenium.chrome.ChromeDriver;

public class Walmart {
	public static void main(String[] args) {
		
		//Open the browser
		ChromeDriver driver = new ChromeDriver();
		
		//Maximize the browser
		driver.manage().window().maximize();
		
		//Enter into WalmartHomepage
		driver.get("https://www.walmart.com/");
		
		//Close the browser
		driver.close();
	}

}