package selenium;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class mousehover {
	public static void main (String[] args) throws IOException, InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\selenium\\web driver\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		WebElement hoverElement = driver.findElement(By.id("nav-logo-sprites"));
		Actions actions = new Actions(driver);
		 actions.moveToElement(hoverElement).perform();
		 Thread.sleep(3000);
		 driver.quit();
	}
	

}
