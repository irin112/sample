package selenium;


	import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;


		public class frameindex  {
		    public static void main(String[] args) {

		        WebDriver driver = new ChromeDriver();
		        driver.get("https://demoqa.com/frames");

		        driver.switchTo().frame(0); // Switch using index

		        String text = driver.findElement(By.id("sampleHeading")).getText();
		        System.out.println(text);

		        driver.switchTo().defaultContent(); // Back to main page
		        driver.quit();
		    }
		}

	



