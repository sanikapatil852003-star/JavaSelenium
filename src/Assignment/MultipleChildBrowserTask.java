package Assignment;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MultipleChildBrowserTask {
	public static void main(String[] args) throws InterruptedException {
		
		String facebook="https://www.facebook.com/nopCommerce";
		String twitter="https://x.com/nopCommerce";
		String youtube="https://www.youtube.com/user/nopCommerce";
		String google="https://workspaceupdates.googleblog.com/";
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		Actions act=new Actions(driver);
		act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
		Thread.sleep(2000);
		List<WebElement> social=driver.findElements(By.xpath("//a[@target='_blank']")); //common attribute
		for (WebElement web : social) {
		     web.click();
			Thread.sleep(1000);
		}
		Thread.sleep(2000);		
		String parent=driver.getWindowHandle();
		Set<String> childs = driver.getWindowHandles(); //switch to child pages
		for (String string : childs) 
		{
			driver.switchTo().window(string);
			//verification
			String actual_url=driver.getCurrentUrl();
			if(facebook.equals(actual_url)) 
			{
				Thread.sleep(1000);
			    driver.findElement(By.xpath("(//input[@name='email'])[2]")).sendKeys("abc12@gmail.com");
			    Thread.sleep(2000);
				driver.findElement(By.xpath("(//input[@name='pass'])[2]")).sendKeys("abc123");
				Thread.sleep(3000);

			}
			else if(twitter.equals(actual_url))
			{
				Thread.sleep(4000);
				WebElement createAcc=driver.findElement(By.xpath("//span[contains(text(),'Create account')]"));
				createAcc.click();
				Thread.sleep(3000);
				driver.findElement(By.xpath("//input[@autocomplete='name']")).sendKeys("sanika");
				Thread.sleep(2000);
				driver.findElement(By.xpath("//input[@autocomplete='email']")).sendKeys("sanika2@gmail.com");
				Thread.sleep(5000);
			}
			else if(youtube.equals(actual_url)) 
			{
				driver.findElement(By.xpath("//input[@name='search_query']")).sendKeys("Sourav Joshi");
				driver.findElement(By.xpath("//button[@title='Search']")).click();
				Thread.sleep(3000);
			}
			else if(google.equals(actual_url)) 
			{
				Thread.sleep(3000);
				Actions actions = new Actions(driver);
				WebElement adminSecurity=driver.findElement(By.xpath("//span[contains(text(),'Admin & security')]"));
				actions.moveToElement(adminSecurity).perform();
				
				WebElement googleVault =driver.findElement(By.xpath("//a[contains(text(),'Google Vault')]"));
                actions.moveToElement(googleVault ).perform();
             
                Thread.sleep(2000);	
			} 
			Thread.sleep(4000);
        }
		
		Thread.sleep(2000);
		driver.switchTo().window(parent);
		System.out.println("return to DemoWebShop");
		Thread.sleep(3000);
		act.keyDown(Keys.PAGE_UP).keyDown(Keys.PAGE_UP).perform();
		driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("Jewelry");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		Thread.sleep(4000);
		
        driver.quit();
	}
}
