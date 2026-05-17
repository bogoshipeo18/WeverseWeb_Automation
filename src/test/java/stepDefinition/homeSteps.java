package stepDefinition;

import org.testng.Assert;

import Browser.browser;
import Pages.homePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class homeSteps {

	@Given("user opens the browser")
	public void user_opens_the_browser() throws Exception{
	    
		browser.openBrowser();
	}

	@When("user navigates to Weverse")
	public void user_navigates_to_weverse() throws Exception {
	    
		browser.navigate("Global Fandom Platform - Weverse");
	}

	@Then("user verifies the title {string}")
	public void user_verifies_the_title(String expectedTitle) throws Exception {
		
		String actualTitle = homePage.pageTitle();
		Assert.assertEquals(actualTitle, expectedTitle);
	}

	@And("user enters search data {string}")
	public void user_enters_search_data(String artist) throws Exception{
	    Thread.sleep(2000);
		homePage.clickElement("Search Communities");
		Thread.sleep(2000);
		homePage.searchTextBox(artist);
	}

	@Then("user should click artist {string} in results")
	public void user_should_click_artist_in_results(String result) throws Exception{
	    Thread.sleep(2000);
		homePage.clickArtist(result);
	}

}
