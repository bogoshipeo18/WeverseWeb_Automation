package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Browser.browser;

public class homePageObjects extends browser {

	public static By logo = By.xpath("//a[@href = 'https://weverse.io']/span");
	public static By recommended = By.xpath("//strong[text()='Recommended']");
	public static By recList = By.xpath("//div[@data-prevent-click-away='true']/div/ul/li");
	public static By searchArtist = By.xpath("//input[@placeholder='Enter artist name']");
	public static By autoSuggestion = By.xpath("//ul[@class='global-search-community-list-view-_-container']/li");
	public static By loginButton = By.xpath("//button/span[text()='Login']");
	//ul[@class='global-search-community-list-view-_-container']
	public static WebElement logo()
	{
		WebElement element = driver.findElement(logo);
		return element;
	}
	
	public static WebElement recommended()
	{
		WebElement element = driver.findElement(recommended);
		return element;
	}
	
	public static List<WebElement> recList() {
		List <WebElement> element = driver.findElements(recList);
		return element;
	}
	
	public static WebElement searchArtist() {
		WebElement element = driver.findElement(searchArtist);
		return element;
	}
	
	public static List<WebElement> autoSuggestion() {
		List <WebElement> element = driver.findElements(autoSuggestion);
		return element;
	}
	
	public static WebElement loginButton() {
		WebElement element = driver.findElement(loginButton);
		return element;
	}
}
