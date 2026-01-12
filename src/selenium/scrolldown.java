package selenium;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class scrolldown {
	public static void main (String[] args) throws IOException {
		System.setProperty("webdriver.chrome.driver","C:\\selenium\\web driver\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		//scrolldown
		// JavascriptExecutor js=(JavascriptExecutor) driver;
		//js.executeScript("window.scrollBy(0,1000)");
		//scroll to top
		//JavascriptExecutor js=(JavascriptExecutor) driver;
		//js.executeScript("window.scrollTo(0,0");
		//scroll until element is visible
		//WebElement element =driver.findElement(By.id("targetElement"));
		//JavascriptExecutor js=(JavascriptExecutor) driver;
		//js.executeScript("argument[0].scrollIntoView(true):",element);
		//scroll half of the page
		JavascriptExecutor js=(JavascriptExecutor) driver;
		long pageHeight = (Long) js.executeScript("return document.body.scrollHeight");
		js.executeScript("window.scrollTo(0, arguments[0])", pageHeight / 2);
		File f=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		Files.copy(f,new File("C:\\screenshot\\halfofpage.jpg"));
		
		
	}
}


