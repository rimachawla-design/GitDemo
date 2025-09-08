import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class selintroduction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		//Invoking browser
        //Chrome - ChromeDriver exten - methods -close - get 
		//Firefox- firefox Driver - method- close- get 
		//Safari - SafariDriver - method - close- get 
		//WebDriver - method - get 
		//Webdriver methods+ class methods 
		//steps to invoke chrome driver 
		//Selenimu manager 
		
		//chromedriver.exe- chrome browser
		System.setProperty("webdriver.chrome.driver","/Users/Reema/Documents/chromedriver.exe");
		
		//webdriver.chrome.driver- value of path 
		WebDriver  driver= new ChromeDriver();
		
	
		driver.get("https://rahulshettyacademy.com");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		driver.close();
		driver.quit();
	}

}
