package RedBuspageLayerpackage;



	import java.util.List;

	import org.openqa.selenium.Keys;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.FindBys;
	import org.openqa.selenium.support.PageFactory;

	import RedBusBaseLayerPackage.BaseClassRedBus;
	import RedBusUtilityLayerPackage.CalendarClass;
	import RedBusUtilityLayerPackage.WebUtilsClass;

	public class SearchBusPage extends BaseClassRedBus{
		
		@FindBy(id = "src")
		WebElement fromPlace;
		
		@FindBy(id = "dest")
		WebElement destinationPlace;
		
		@FindBy(xpath = "//div[@class='labelCalendarContainer']")
		WebElement calendarButton;
		
		@FindBy(xpath="//div[@class='DayNavigator__IconBlock-qj8jdz-2 iZpveD'][2]")
		WebElement existingMonth;
		
		@FindBys(@FindBy(xpath = "//div[@class='DayTiles__CalendarDaysBlock-sc-1xum02u-0 isgDNj']/child::span"))
		List<WebElement> dateList;
		
		@FindBy(xpath="//div[@class='DayNavigator__IconBlock-qj8jdz-2 iZpveD'][3]")
		WebElement nxtButton;
		
		@FindBy(id = "search_button")
		WebElement searchButton;
		
		public SearchBusPage() {
			PageFactory.initElements(driver, this);
		}
		
		public void fromAndTo(String from, String to) throws InterruptedException {
			Actions act = new Actions(driver);
			
			WebUtilsClass.sendKeys(fromPlace,from);
			Thread.sleep(2000);
			act.keyDown(Keys.ENTER).keyUp(Keys.ENTER).build().perform();
			//act.sendKeys(Keys.ENTER).build().perform();
			Thread.sleep(2000);
			WebUtilsClass.sendKeys(destinationPlace, to);
			Thread.sleep(2000);
			act.keyDown(Keys.ENTER).keyUp(Keys.ENTER).build().perform();
			//act.sendKeys(Keys.ENTER).build().perform();
		}
		
		public void calendarFunction(String monthAndYear, String day) throws InterruptedException {
			
			CalendarClass.calendarMonth(existingMonth, monthAndYear, nxtButton);
			Thread.sleep(2000);
			CalendarClass.calendarDate(dateList, day);
			
			
		}
		
		public void searchFuntion() {
			
			WebUtilsClass.click(searchButton);
		}

	}

