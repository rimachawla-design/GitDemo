import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class handlingcalendarUI {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String monthNumber="3";
String date="20";
String year="2026";
String[] expectedlist= {monthNumber,date,year};
int monthIndex = Integer.parseInt(monthNumber) - 1;

//chromedriver.exe- chrome browser
System.setProperty("webdriver.chrome.driver","/Users/Reema/Documents/chromedriver.exe");

//webdriver.chrome.driver- value of path 
WebDriver  driver= new ChromeDriver();
driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
driver.findElement(By.cssSelector(".react-date-picker__inputGroup")).click();
driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click();
driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click();
driver.findElement(By.xpath("//button[text()='"+year+"']")).click();
List<WebElement> months = driver.findElements(By.cssSelector(".react-calendar__tile.react-calendar__year-view__months__month"));
months.get(monthIndex).click();;
driver.findElement(By.xpath("//abbr[text()='"+date+"']")).click();
System.out.println(driver.findElement(By.cssSelector(".react-date-picker__inputGroup")).getText());
List <WebElement> actuallist = driver.findElements(By.cssSelector(".react-date-picker__inputGroup__input"));
for (int i=0; i<actuallist.size();i++)
{
	System.out.println(actuallist.get(i).getAttribute("value"));
	Assert.assertEquals(actuallist.get(i).getAttribute("value"), expectedlist[i]);
	
}
driver.close();
	}

}
