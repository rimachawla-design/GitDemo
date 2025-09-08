import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MaxBrowserDelcookies {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","/Users/Reema/Documents/chromedriver.exe");

		//webdriver.chrome.driver- value of path 
		WebDriver  driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().deleteCookieNamed("sessionKey");// if it is required  , any session key needs to delete
		//click on any link 
		//login page url- verify login page url
		
		driver.get("http://www.google.com");
		
		//take screenshots 
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File("C:\\Users\\Reema\\Screenshot(20).png"));
	}

}
