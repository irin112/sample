package selenium;

import java.io.IOException;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;


public class windowhandling {
	public static void main (String[] args) throws IOException {
		System.setProperty("webdriver.chrome.driver","C:\\selenium\\web driver\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/browser-windows");
		driver.manage().window().maximize();
		String parentWindow = driver.getWindowHandle();
		 driver.findElement(By.id("windowButton")).click();
		 Set<String> allWindows = driver.getWindowHandles();
		 for (String window : allWindows) {
	            if (!window.equals(parentWindow)) {
	                driver.switchTo().window(window);
	                System.out.println("Child Window Text: "
	                        + driver.findElement(By.id("sampleHeading")).getText());
	                driver.close(); 
	                 }
		 }

		 // Switch back to parent window
	        driver.switchTo().window(parentWindow);
	        driver.quit();
	    }
	}
	

