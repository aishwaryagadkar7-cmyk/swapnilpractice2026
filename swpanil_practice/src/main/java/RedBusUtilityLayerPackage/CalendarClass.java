package RedBusUtilityLayerPackage;


	import java.util.List;

	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.interactions.Actions;

	import RedBusBaseLayerPackage.BaseClassRedBus;

	public class CalendarClass extends BaseClassRedBus{
		
		public static void calendarMonth(WebElement monthAll, String monthAndYear, WebElement nxtButton) {
			
			while(true)
			{
				String existingMonth = monthAll.getText();
				if(existingMonth.contains(monthAndYear))
				{
					break;
				}
				else
				{
					nxtButton.click();
				}
			}
			
		}
		
		public static void calendarDate(List<WebElement>dateAll, String date) {
			
			Actions act = new Actions(driver);
			
			for(WebElement wb:dateAll)
			{
				String desiredDate = wb.getText();
				if(desiredDate.contains(date))
				{
					wb.click();
					break;
				}
			}
		}

	}


