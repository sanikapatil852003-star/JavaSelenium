package WebDriverMethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class OpenInDiffTab extends BaseClass{
	public static void main(String[] args) throws InterruptedException {
		preCondition();
		List<WebElement> links = driver.findElements(By.xpath("//div[@class='header-links']/ul/li/a"));
		Actions act=new Actions(driver);
		for (WebElement web : links) {
			act.keyDown(Keys.CONTROL).click(web).perform();
			Thread.sleep(2000);	
		}
		Thread.sleep(2000);
		postCondition();
	}


}
