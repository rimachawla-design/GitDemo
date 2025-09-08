import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment5 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver","/Users/Reema/Documents/chromedriver.exe");

		//webdriver.chrome.driver- value of path 
		WebDriver  driver= new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.id("autocomplete")).sendKeys("Unit");
		Thread.sleep(3000);
		List<WebElement> options =driver.findElements(By.cssSelector("inputs['ui-autocomplete-input'] a"));


		for(WebElement option :options)

		{

		if(option.getText().equalsIgnoreCase("United States(USA)"))

		{

		option.click();

		break;

	}

}
	}
}
