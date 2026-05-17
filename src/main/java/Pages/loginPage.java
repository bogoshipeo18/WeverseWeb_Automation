package Pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Browser.browser;
import Locators.homePageObjects;
import Locators.loginPageObjects;

public class loginPage extends browser {

	/*public static void clickLoginOption(String text) {
		try {
			wait.until(ExpectedConditions.visibilityOf(loginPageObjects.weverseAccount()));
			List<WebElement> element = loginPageObjects.loginOptions();
			for (int i = 0; i <= element.size(); i++) {
				if (element.get(i).getText().equalsIgnoreCase(text)) {
					element.get(i).click();
					break;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("LoginPage - Login Options");
		}
	}*/
	
	public static void backToHome() {
		
		driver.navigate().back();
	}
}
