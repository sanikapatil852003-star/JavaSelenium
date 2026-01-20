package Assignment;

import org.openqa.selenium.chrome.ChromeDriver;

public class farmcart {
	public static void main(String [] args) {
		
		//Open the browser
		ChromeDriver driver= new ChromeDriver();
		
		//Maximize the browser
		driver.manage().window().maximize();
		
		//Enter into farmcartHomepage
		driver.get("https://farmkartgroup.com/");
		
		//Close the browser
		driver.close();
	
	
	}
	

}
