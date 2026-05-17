package mainTesting;

import org.openqa.selenium.By;

import Browser.browser;
import Pages.artistPage;
import Pages.homePage;
import Pages.loginPage;

public class mainMethod {

	public static void main(String[] args) throws Exception {
		
		browser.openBrowser();
		browser.navigate("Global Fandom Platform - Weverse");
		Thread.sleep(2000);
		//homePage.clickLogin();
		//Thread.sleep(2000);
		//loginPage.backToHome();
		//Thread.sleep(5000);
		homePage.clickElement("Search Communities");
		Thread.sleep(2000);
		homePage.searchTextBox("BTS");
		Thread.sleep(2000);
		homePage.clickArtist("BTS");
		Thread.sleep(2000);
		artistPage.fetchUrl();
		Thread.sleep(2000);
		artistPage.clickJoinNow();
		Thread.sleep(2000);
		artistPage.handleAlert();
		Thread.sleep(2000);
		artistPage.clickMember("Jin");
		Thread.sleep(2000);
		artistPage.fetchHighlights("media-video","BTS");
		
		//browser.closeBrowser();
	}
}
