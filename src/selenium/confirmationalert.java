package selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class confirmationalert {
	    public static void main(String[] args) {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demoqa.com/alerts");

	        driver.findElement(By.id("confirmButton")).click();

	        Alert alert = driver.switchTo().alert();
	        System.out.println(alert.getText());

	        alert.dismiss(); 
	     // Click Cancel
	        driver.quit();
	    }
	}



