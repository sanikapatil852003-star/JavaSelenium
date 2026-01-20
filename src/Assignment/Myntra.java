package Assignment;

import org.openqa.selenium.chrome.ChromeDriver;

public class Myntra {
	public static void main(String [] args) {
		
		//Open the browser
		ChromeDriver driver = new ChromeDriver();
		
		//Maximize the browser
		driver.manage().window().maximize();
		
		//Enter into MyntraShopping For Women page
		driver.get("https://www.myntra.com/shop/women");
		
		//Close the browser
		driver.close();
		
	}

}
