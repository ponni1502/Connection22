package Introduction;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Seleniu {
	public static void main (String[]args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\sugun\\eclipse-workspace\\Connection22\\drive\\chromedriver.exe");
		ChromeOptions options =new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");
		
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://www.flipkart.com/");
		
	}

}
