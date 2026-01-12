package selenium;

import java.io.IOException;

import org.openqa.selenium.chrome.ChromeDriver;

public class framepractise {
	public static void main (String[] args) throws IOException {
		System.setProperty("webdriver.chrome.driver","C:\\selenium\\web driver\\chromedriver-win64\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
		driver.manage().window().maximize();
}
}
