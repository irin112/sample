package selenium;

import org.openqa.selenium.chrome.ChromeDriver;

public class seleniumprogram {

	public static void main(String[] args) {
		// TODO Auto-generated method stubs
		System.setProperty("webdriver.chrome.driver", "C:\\selenium\\web driver\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		 driver.manage().window().maximize();
		 

	}

}
