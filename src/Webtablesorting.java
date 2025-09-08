import java.util.List;
import java.util.stream.Collectors;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webtablesorting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","/Users/Reema/Documents/chromedriver.exe");

		//webdriver.chrome.driver- value of path 
		WebDriver  driver= new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		//click on column
	driver.findElement(By.xpath("//tr/th[1]")).click();
	
	//capture all the webelements into the list
	List<WebElement> elementsList= driver.findElements(By.xpath("//tr/td[1]"));
	
	//capture the text in all web elements in to new(original) list 
		List<String> originalList = elementsList.stream().map(s->s.getText()).collect(Collectors.toList());
		
	//sort on the original list of step 3 -> sorted list 
		List<String> sortedList = originalList.stream().sorted().collect(Collectors.toList());
		
		//compare original list vs sorted list
		org.testng.Assert.assertTrue(originalList.equals(sortedList));
		
		//build custom methods using selenium mapper
		//scan the name column with the getText "Beans"-> print the price of the rice
		//Automating Pagination Scenarios to search the data using do while loop
		
		List<String>price; 
		do 
		{
				List<WebElement> rows= driver.findElements(By.xpath("//tr/td[1]"));			
			price=rows.stream().filter(s->s.getText().contains("Rice")).map(s->getPriceVeggie(s)).collect(Collectors.toList());
			price.forEach(a->System.out.println(a));
			if(price.size()<1)
			{
				driver.findElement(By.cssSelector("[aria-label='Next']")).click();
			}
			}while (price.size()<1);
	}
			
					

		
	

	private static String getPriceVeggie(WebElement s) {
		// TODO Auto-generated method stub
		String pricevalue=s.findElement(By.xpath("following-sibling::td[1]")).getText();
		
		return pricevalue;
	}

}
