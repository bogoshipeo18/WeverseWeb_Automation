package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Browser.browser;

public class loginPageObjects extends browser {

	public static By weverseAccount = By.xpath("//span[@class='icon_icon__pV3ER']");
	public static By loginOptions = By.xpath("//ul[@class='AuthEntranceWidgeUI_button_wrapper__LOalA']/li");

	public static WebElement weverseAccount() {
		WebElement element = driver.findElement(weverseAccount);
		return element;
	}
	
	public static List<WebElement> loginOptions() {
		List <WebElement> element = driver.findElements(loginOptions);
		return element;
	}
}
