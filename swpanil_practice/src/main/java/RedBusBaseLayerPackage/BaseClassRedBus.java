package RedBusBaseLayerPackage;

import java.time.Duration;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.chrome.ChromeOptions;
	import org.openqa.selenium.edge.EdgeDriver;

	import io.github.bonigarcia.wdm.WebDriverManager;

	public class BaseClassRedBus {
		
		protected static WebDriver driver;
		
		public static void initialization(String browser, String url) {
			
			if(browser.equals("chrome"))
			{
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			}
			else if(browser.equals("edge"))
			{
				WebDriverManager.edgedriver().setup();
				driver = new EdgeDriver();
			}
			else if(browser.equals("incognito"))
			{
				WebDriverManager.chromedriver().setup();
				ChromeOptions opt = new ChromeOptions();
				opt.addArguments("--incognito");
				driver = new ChromeDriver(opt);
				}
			else if (browser.equals("headless"))
			{
				WebDriverManager.chromedriver().setup();
				ChromeOptions opt = new ChromeOptions();
				opt.addArguments("--headless");
				driver = new ChromeDriver(opt);
			}
			else
			{
				System.out.println("Invalid browser name");
			}
			
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
			driver.manage().deleteAllCookies();
			driver.get(url);

			
		}
		
		public static void closeBrowser() {
			driver.quit();
		}

	}


