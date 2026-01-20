package PopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalendarWithTextField {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		Thread.sleep(2000);
		driver.findElement(By.id("datepicker2")).sendKeys("12/12/2025");
		Thread.sleep(2000);
	}

}
