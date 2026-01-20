package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CommunityPollTask {
	public static void main(String[] args) throws InterruptedException {
		 ChromeDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			Thread.sleep(1000);
			
			driver.get("https://demowebshop.tricentis.com/");
			
			Thread.sleep(1000);
			
			WebElement communitypoll= driver.findElement(By.xpath("//strong[text()='Community poll']"));
			 
		    System.out.println("Text in targeted WebElement is:"+communitypoll.getText());
				
		    Thread.sleep(3000);
				
			driver.close();
			
	}

}
