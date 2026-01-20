package Assignment;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OmayaBlogSpot {
	public static void main(String[] args) throws InterruptedException {
		
		String facebookurl="https://www.facebook.com/";
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(13));
		driver.get("https://omayo.blogspot.com/");
		String parent=driver.getWindowHandle();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Dropdown']")).click();
		WebElement facebook=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Facebook']")));
		Actions act= new Actions(driver);
		act.keyDown(Keys.CONTROL).click(facebook).perform();
		Set<String> childs=driver.getWindowHandles();
		for(String str :childs) {
			driver.switchTo().window(str);
			String actual_url=driver.getCurrentUrl();
			if(actual_url.equals(facebookurl)){
				driver.findElement(By.xpath("//a[contains(@id,'u_0_0_')]")).click();
			}
		}
		driver.switchTo().window(parent);
		driver.navigate().refresh();
		WebElement button3=wait.until(ExpectedConditions.elementToBeClickable(By.id("timerButton")));
		button3.click();
		Alert alt=driver.switchTo().alert();
		System.out.println(alt.getText());
		alt.accept();
		Thread.sleep(3000);
		driver.quit();
	}
	

}
