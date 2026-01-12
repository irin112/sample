package selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class alert {
	    public static void main(String[] args) {
	    	System.setProperty("webdriver.chrome.driver","C:\\selenium\\web driver\\chromedriver-win64\\chromedriver.exe");

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demoqa.com/alerts");

	        driver.findElement(By.id("alertButton")).click();

	        Alert alert = driver.switchTo().alert();
	        System.out.println(alert.getText());

	  alert.accept(); 
	   //simple alert ok  
	 
	        
	        driver.quit();
	    }
	}



	
