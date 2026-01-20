package Assignment;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import WebDriverMethods.BaseClass;

public class ProductInDiffTab extends BaseClass{
	public static void main(String[] args) throws InterruptedException {
		
		preCondition();
		login();
		String parent = driver.getWindowHandle();

		List<WebElement> products = driver.findElements(By.xpath("//ul[@class='top-menu']/li"));
		Actions act=new Actions(driver);
		for (WebElement web : products) {
			act.keyDown(Keys.CONTROL).click(web).perform();
			Thread.sleep(2000);	
		}
		Thread.sleep(2000);
		Set<String> allWindows = driver.getWindowHandles();
		int childBrowsers = allWindows.size() - 1;
		System.out.println("Total Child Browsers Opened is:"+childBrowsers);
		
		driver.switchTo().window(parent);
		Thread.sleep(2000);
		logout();
		Thread.sleep(2000);
		postCondition();
	}

}




//1.Open the browser 
//Maximize 
//2.Enter into dws home page 
//3.Do login 
//After login open the products in diff tab like books computer electronics apperal and shoes open all 7 products 
//4.After opening check how many child browser is open 
//5.Logout in dws page 
//6.Close 
