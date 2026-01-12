package selenium;

import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowhandling2 {
	public static void main (String[] args) throws IOException {
		System.setProperty("webdriver.chrome.driver","C:\\selenium\\web driver\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/windows");
		driver.manage().window().maximize();
		String parentWindowHandle = driver.getWindowHandle();
		System.out.println("Parent Window Title: " + driver.getTitle());
		System.out.println("Parent Window Handle: " + parentWindowHandle);
		driver.findElement(By.linkText("Click Here")).click();
		Set<String>allWindowHandles=driver.getWindowHandles();
		Iterator<String> iterator = allWindowHandles.iterator();
		String mainwindow=iterator.next();
		String childWindow=iterator.next();
		driver.switchTo().window(childWindow);
		System.out.println("Child Window Title: " + driver.getTitle());
		String childText = driver.findElement(By.tagName("h3")).getText();
		System.out.println("Text on Child Window: " + childText);
		driver.close();
}
}
