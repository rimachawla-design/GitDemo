import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class assignment3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.setProperty("webdriver.chrome.driver","/Users/Reema/Documents/chromedriver.exe");
		
		//webdriver.chrome.driver- value of path 
		WebDriver  driver= new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/");
		driver.findElement(By.linkText("Multiple Windows")).click();
		driver.findElement(By.cssSelector("a[href='windows']")).click();
		Set <String> windows=driver.getWindowHandles();//parentid; //childid;//subchildId
		Iterator<String>it =windows.iterator();
		String parentid= it.next();
				driver.switchTo().window(it.next());
				System.out.println(driver.findElement(By.xpath("//div/h3")).getText());
				driver.switchTo().window(parentid);
				System.out.println(driver.findElement(By.xpath("//div[@id='content']/div/h3")).getText());
				
		
		
		
		
	}
}
