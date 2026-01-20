package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NaukriPageFileUploadPopUp {
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.naukri.com/");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()='Register']")).click();
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys("abc");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("lmn2808@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("abcdef");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='mobile']")).sendKeys("9012783456");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//h2[@class='main-3']")).click();
		Thread.sleep(1000);
		WebElement resumeupload = driver.findElement(By.xpath("(//button[@type='button'])[2]"));
		resumeupload.sendKeys("C:\\Users\\usr\\Downloads.pdf");
		Thread.sleep(5000);
//		driver.findElement(By.xpath("//button[@type='submit']")).click();
//		Thread.sleep(3000);
//		driver.close();	
	}

}
