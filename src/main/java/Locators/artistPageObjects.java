package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import Browser.browser;

public class artistPageObjects extends browser{

	public static By artistName = By.xpath("//a[@class='global-header-community-logo-_-link']");
	public static By joinNowButton = By.xpath("//span[text()='Join Now']");
	public static By alertContent = By.xpath("//div[@class='common-modal-_-content']");
	public static By alertCancel = By.xpath("//span[text()='Cancel']");
	public static By alertOK = By.xpath("//span[text()='OK']");
	public static By memberList = By.xpath("//span[@class='about-module-v2-_-info_name']");
	public static By memberInfo = By.xpath("//p[@class='about-module-v2-_-info_description']");
	public static By highlightList = By.xpath("//main[@class='community-highlight-index-_-main']/div");
	public static By noticeList = By.xpath("//div[@class='notice-module-v2-_-highlight_notice_item_wrap']/div");
	public static By commentsList = By.xpath("//div[@class='artist-comments-module-v2-_-item_wrap']/div");
	public static By commentsCarousel = By.xpath("//div[@class='artist-comments-module-v2-_-body artist-comments-module-v2-_--scrollable_comment']");
	//div[@class='artist-comments-module-v2-_-item_wrap']
	
	public static By nextArrow = By.xpath("//div[@class='artist-comments-module-v2-_-page_button_wrap artist-comments-module-v2-_--next']");
	public static By prevArrow = By.xpath("//div[@class='artist-comments-module-v2-_-page_button_wrap artist-comments-module-v2-_--prev']");
	//div[@class='DivAsButton-_-div_as_button about-module-v2-_-info_profile']
	//span[@class='about-module-v2-_-info_name']
	public static By postBy = By.xpath( "//div[@class='avatar-decorator-_-title -multiline']");
	public static By postCommentBox = By.xpath("//textarea[@placeholder='Write a comment.']");
	public static By postText = By.xpath("//p[@class='p']");
	public static By videoAside = By.xpath("//aside");
	
	public static WebElement artistName()
	{
		WebElement element = driver.findElement(artistName);
		return element;
	}
	
	public static WebElement joinNowButton()
	{
		WebElement element = driver.findElement(joinNowButton);
		return element;
	}
	
	public static WebElement alertContent()
	{
		WebElement element = driver.findElement(alertContent);
		return element;
	}
	
	public static WebElement alertCancel()
	{
		WebElement element = driver.findElement(alertCancel);
		return element;
	}
	
	public static WebElement alertOK()
	{
		WebElement element = driver.findElement(alertOK);
		return element;
	}
	
	public static List<WebElement> memberList() {
		List <WebElement> element = driver.findElements(memberList);
		return element;
	}
	
	public static WebElement memberInfo()
	{
		WebElement element = driver.findElement(memberInfo);
		return element;
	}
	
	public static List<WebElement> highlightList() {
		List <WebElement> element = driver.findElements(highlightList);
		return element;
	}
	
	public static List<WebElement> noticeList() {
		List <WebElement> element = driver.findElements(noticeList);
		return element;
	}
	
	public static List<WebElement> commentsList() {
		List <WebElement> element = driver.findElements(commentsList);
		return element;
	}
	
	public static WebElement commentsCarousel()
	{
		WebElement element = driver.findElement(commentsCarousel);
		return element;
	}
	
	public static WebElement nextArrow()
	{
		WebElement element = driver.findElement(nextArrow);
		return element;
	}
	
	public static WebElement prevArrow()
	{
		WebElement element = driver.findElement(prevArrow);
		return element;
	}
	
	public static WebElement postText()
	{
		WebElement element = driver.findElement(postText);
		return element;
	}
	
	public static WebElement postBy()
	{
		WebElement element = driver.findElement(postBy);
		return element;
	}
	
	public static WebElement postCommentBox()
	{
		WebElement element = driver.findElement(postCommentBox);
		return element;
	}
	
	public static WebElement mainScroll() 
	{
	    return driver.findElement(By.xpath("//main[@class='community-highlight-index-_-main']"));
	}
	
	public static WebElement videoAside()
	{
		WebElement element = driver.findElement(videoAside);
		return element;
	}

}
