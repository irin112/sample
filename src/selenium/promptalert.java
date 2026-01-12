package selenium;


	import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class  promptalert {
	    public static void main(String[] args) {

	        WebDriver driver = new ChromeDriver();
	        driver.get("https://demoqa.com/alerts");

	        driver.findElement(By.id("promtButton")).click();

	        Alert alert = driver.switchTo().alert();
	        alert.sendKeys("Irin");
	        alert.accept();

	        driver.quit();
	    }
	}


