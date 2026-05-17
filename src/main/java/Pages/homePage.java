package Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Browser.browser;
import Locators.artistPageObjects;
import Locators.homePageObjects;
//import io.opentelemetry.api.internal.StringUtils;
import org.apache.commons.lang3.StringUtils;


public class homePage extends browser {

	//GET THE TITLE OF THE PAGE
	public static String pageTitle() {
		return driver.getTitle();
	}
	
	//CHECK IF THE HOME PAGE IS LOADED
	/*public boolean isHomePageLoaded() {
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOf(homePageObjects.logo()));
	        return true;
	    } catch (Exception e) {
	        return false;
	    }
	}*/
	
	/*public static void clickLogin() {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(homePageObjects.loginButton()));
			WebElement element = homePageObjects.loginButton();
			element.click();
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("HomePage - Login");
		}
	}*/
	
	
	public static void clickElement(String text) {
		try {
			wait.until(ExpectedConditions.visibilityOf(homePageObjects.recommended()));
			List<WebElement> element = homePageObjects.recList();
			for (int i = 0; i < element.size(); i++) {
				if (element.get(i).getText().equalsIgnoreCase(text)) {
					element.get(i).click();
					break;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("HomePage - Search Communities");
		}
	}
	
	
	public static void searchTextBox(String data) {
		try {
			wait.until(ExpectedConditions.visibilityOf(homePageObjects.searchArtist()));
			homePageObjects.searchArtist().sendKeys(data);
		} catch (Exception e) {
			System.out.println("HomePage - Search Artist" + e);
		}
	}
	
	//element.get(i).getText().contains(text)
	//StringUtils.containsIgnoreCase(element.get(i).getText(), text)
	public static void clickArtist(String text) {
		try {
			wait.until(ExpectedConditions.visibilityOf(homePageObjects.searchArtist()));
			List<WebElement> element = homePageObjects.autoSuggestion();
			for (int i = 0; i < element.size(); i++) {
				if (StringUtils.containsIgnoreCase(element.get(i).getText(), text)) {
					element.get(i).click();
					break;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("HomePage - Select Artist");
		}
	}

}
