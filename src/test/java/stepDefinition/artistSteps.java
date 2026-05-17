package stepDefinition;

import org.testng.Assert;

import Browser.browser;
import Locators.artistPageObjects;
import Pages.artistPage;
import Pages.homePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class artistSteps extends browser {
	
	@Given("user opens the browser again")
	public void user_opens_the_browser_again() throws Exception{
	    
		browser.openBrowser();
	}

	@When("user navigates to Weverse again")
	public void user_navigates_to_weverse_again() throws Exception {
	    
		browser.navigate("Global Fandom Platform - Weverse");
	}

	@And("user enters search data {string} again")
	public void user_enters_search_data_again(String artist) throws Exception{
	    Thread.sleep(2000);
		homePage.clickElement("Search Communities");
		Thread.sleep(2000);
		homePage.searchTextBox(artist);
	}

	@Then("user should click artist {string} in results again")
	public void user_should_click_artist_in_results_again(String result) throws Exception{
	    Thread.sleep(2000);
		homePage.clickArtist(result);
	}

	@Given("user is on the artist page")
	public void user_is_on_the_artist_page() throws Exception {
		Thread.sleep(2000);
		String currentURL = artistPage.artistName();
	}

	@Then("user fetches the artist page URL")
	public void user_fetches_the_artist_page_url() throws Exception {
		Thread.sleep(2000);
		String currentURL = artistPage.fetchUrl();
		Assert.assertTrue(currentURL.endsWith("highlight"), 
		"URL does not end with 'highlight'. Current URL: " + currentURL);
	}

	@And("user clicks on Join Now button")
	public void user_clicks_on_join_now_button() throws Exception {
		Thread.sleep(2000);
	    artistPage.clickJoinNow();
	}

	@And("user handles alert if present")
	public void user_handles_alert_if_present() throws Exception {
		Thread.sleep(2000);
		artistPage.handleAlert();
	}

	@And("user clicks on member {string}")
	public void user_clicks_on_member(String member) throws Exception {
		Thread.sleep(2000);
		artistPage.clickMember(member);
	}

	@And("user fetches {string} highlights for artist {string}")
	public void user_fetches_highlights_for_artist(String choice, String artist) throws Exception {
		Thread.sleep(2000);
		artistPage.fetchHighlights(choice,artist);
	}

}
