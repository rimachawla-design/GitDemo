import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.asserts.SoftAssert;


public class Brokenlinks {

	public static void main(String[] args) throws MalformedURLException, IOException {
		// TODO Auto-generated method stub
		//chromedriver.exe- chrome browser
		System.setProperty("webdriver.chrome.driver","/Users/Reema/Documents/chromedriver.exe");

		//webdriver.chrome.driver- value of path 
		WebDriver  driver= new ChromeDriver();
		SoftAssert a= new SoftAssert();
		//broken URL- to check via Network tab in the web console
		//Jave methods will call URL's and get the status code
		//step 1 - is to get all the URLs  tied up to the links using selenium 
		//if status code  > 400 , then that url is notworking - > link which tied  to url is working 
		//a[href*='soapui']
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		List < WebElement> links= driver.findElements(By.cssSelector("li[class='gf-li'] a"));
		for(WebElement link :links)
		{
		
	
		String url = link.getAttribute("href");

		//open connection method to identify the status code ihttps://marketplace.eclipse.org/marketplace-client-intro?mpc_install=1549n the link 
		
			HttpURLConnection conn =  (HttpURLConnection)new URL(url).openConnection();
			conn.setRequestMethod("HEAD");
			conn.connect();
			int respcode= conn.getResponseCode();
			   System.out.println(link.getText() + " -> " + respcode);



	            a.assertTrue(respcode < 400,

	                    "The link with text '" + link.getText() + "' is broken with status code " + respcode);

		   }



        // ✅ Important for SoftAssert to throw collected failures

        a.assertAll();



        driver.quit();

    }



	}
