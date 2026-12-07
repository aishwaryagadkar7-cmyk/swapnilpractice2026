package RedBusUtilityLayerPackage;


	import org.openqa.selenium.WebElement;

	import RedBusBaseLayerPackage.BaseClassRedBus;

	public class WebUtilsClass extends BaseClassRedBus{
		
		public static void sendKeys(WebElement wb, String value) {
			if(wb.isDisplayed() && wb.isEnabled())
			{
				wb.sendKeys(value);
			}
		}
		
		public static void click(WebElement wb) {
			
			if(wb.isDisplayed() && wb.isEnabled())
			{
				wb.click();
			}
		}

	}


