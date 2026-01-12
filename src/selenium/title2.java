
package selenium;

	import org.openqa.selenium.chrome.ChromeDriver;

	public class title2 {
		public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver","C:\\selenium\\web driver\\chromedriver-win64\\chromedriver.exe");
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://www.amazon.in/");
	driver.manage().window().maximize();
	String title=driver.getTitle();
	System.out.println("page Title: "+ title);
	}
	}


