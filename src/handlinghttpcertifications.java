import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.Proxy;
import org.openqa.selenium.Proxy.ProxyType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.AbstractDriverOptions;

public class handlinghttpcertifications {

	public static void main(String[] args) {
		
	// TODO Auto-generated method stub
	ChromeOptions options=new ChromeOptions();//handling https certifcations on automated browsere
	options.setAcceptInsecureCerts(true);//handling https certifications n automated browsers
	// FirefoxOptions options1 = new FirefoxOptions();

	// options1.setAcceptInsecureCerts(true);

	// EdgeOptions options2 = new EdgeOptions();
	Proxy proxy = new Proxy();
	proxy.setHttpProxy("ipaddress:4444");
	options.setCapability("proxy",proxy);
	Map<String, Object> prefs = new HashMap<String, Object>();
	prefs.put("download.default_directory", "/directory/path");
	options.setExperimentalOption("prefs", prefs);
	
		System.setProperty("webdriver.chrome.driver","/Users/Reema/Documents/chromedriver.exe");

		//webdriver.chrome.driver- value of path 
		WebDriver  driver= new ChromeDriver(options);
		
		driver.get("https://expired.badssl.com/");
		System.out.println(driver.getTitle());
		// explre chrome options o set plugins,proxies  on chrome browsers
		
	}

	
	}


