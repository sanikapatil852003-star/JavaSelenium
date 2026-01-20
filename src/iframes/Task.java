package iframes;

import java.time.Duration;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Task {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demo.automationtesting.in/Frames.html");
		WebElement frame = driver.findElement(By.id("singleframe"));
		driver.switchTo().frame(frame);
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Sanika");
		driver.switchTo().parentFrame();
		driver.findElement(By.linkText("Home")).click();
	}

}

//***Switch back to the parent page
//Parent Frame Method
//--->It is used to switch back to the current parent page
//Default Content Method
//--->It is used to switch back directly to the default page(Main Page)