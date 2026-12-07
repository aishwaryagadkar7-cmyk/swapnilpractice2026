package redbusStepDefinition;

import RedBusBaseLayerPackage.BaseClassRedBus;
import RedBuspageLayerpackage.SearchBusPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class StepDefinition extends BaseClassRedBus{
	
	

	
		SearchBusPage search;

		@Given("user should open the redbus site {string} in the {string} browser")
		public void user_should_open_the_redbus_site_in_the_browser(String url, String browsername) {
		    BaseClassRedBus.initialization(browsername, url);
		}

		@When("user enter select {string} city name and {string} destination city name")
		public void user_enter_select_city_name_and_destination_city_name(String string, String string2) throws InterruptedException {
			search = new SearchBusPage();
			search.fromAndTo(string, string2);
		}

		@When("after user selects the {string} and {string} from the given calendar")
		public void after_user_selects_the_and_from_the_given_calendar(String string, String string2) throws InterruptedException {
			search = new SearchBusPage();
			search.calendarFunction(string, string2);
		}

		@When("user clicks on search button")
		public void user_clicks_on_search_button() {
			search = new SearchBusPage();
			search.searchFuntion();
		  
		}

		@When("after that terminate the session")
		public void after_that_terminate_the_session() {
		    BaseClassRedBus.closeBrowser();
		}
	


}