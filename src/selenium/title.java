package selenium;

import org.openqa.selenium.chrome.ChromeDriver;

public class title {
	public static void main(String[] args) {
System.setProperty("webdriver.chrome.driver","C:\\selenium\\web driver\\chromedriver-win64\\chromedriver.exe");
ChromeDriver driver=new ChromeDriver();
driver.get("https://www.meesho.com/");
driver.manage().window().maximize();
String title=driver.getTitle();
System.out.println("page Title: "+ title);
}
}