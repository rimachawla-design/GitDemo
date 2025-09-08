import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scope {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
//Get the count of the links on the page
		//a
System.setProperty("webdriver.chrome.driver","/Users/Reema/Documents/chromedriver.exe");
		
		//webdriver.chrome.driver- value of path 
		WebDriver  driver= new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
System.out.println(driver.findElements(By.tagName("a")).size());

//links count in the footer
WebElement footerdriver=driver.findElement(By.id("gf-BIG"));
System.out.println(footerdriver.findElements(By.tagName("a")).size());
 

//first column in the footer 
WebElement columndriver=footerdriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
System.out.println(columndriver.findElements(By.tagName("a")).size());

//click on each link in the column and check if the pages are opening or not
for (int i=1;i<columndriver.findElements(By.tagName("a")).size();i++)
	
{
	String clickonlinktext=Keys.chord(Keys.CONTROL,Keys.ENTER);
	columndriver.findElements(By.tagName("a")).get(i).sendKeys(clickonlinktext);
	Thread.sleep(5000L);
}

//Getting the titles of the child tabs optimizing while loop
	Set<String> abc= driver.getWindowHandles();
	Iterator<String> it=abc.iterator();
	while (it.hasNext())
	{
		driver.switchTo().window(it.next());
		System.out.println(driver.getTitle());
		
		
	}
	
	}

}
