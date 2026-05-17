package Pages;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Browser.browser;
import Locators.artistPageObjects;
import Locators.homePageObjects;
import ScreenShot.capture;

public class artistPage extends browser{
	
		//GET THE TITLE OF THE PAGE
		public static String pageTitle() {
			return driver.getTitle();
		}

	//CHECK IF THE ARTIST PAGE IS LOADED
	/*public boolean isArtistPageLoaded() {
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOf(homePageObjects.logo()));
	        return true;
	    } catch (Exception e) {
	        return false;
	    }
	}*/
	
		//FETCH ARTIST NAME
		public static String artistName() {
			wait.until(ExpectedConditions.visibilityOf(artistPageObjects.artistName()));
			return artistPageObjects.artistName().getText();
		}
		
		
		//FETCH THE CURRENT URL
		public static String fetchUrl() {
			wait.until(ExpectedConditions.visibilityOf(artistPageObjects.artistName()));
			System.out.println(artistPageObjects.artistName().getText());
			return driver.getCurrentUrl();
		}
		
		//CLICK ON JOIN NOW AS A GUEST USER [ALERT SHOWS]
		public static void clickJoinNow() {
			try {
				wait.until(ExpectedConditions.elementToBeClickable(artistPageObjects.joinNowButton()));
				WebElement element = artistPageObjects.joinNowButton();
				element.click();
			} catch (Exception e) {
				e.printStackTrace();
				System.out.println("ArtistPage - Join Now");
			}
		}
		
		//HANDLE THE ALERS BY CANCELLING TO JOIN
		public static void handleAlert() {
			try {
				wait.until(ExpectedConditions.elementToBeClickable(artistPageObjects.alertCancel()));
				System.out.println(artistPageObjects.alertContent().getText());
				WebElement element = artistPageObjects.alertCancel();
				element.click();
			} catch (Exception e) {
				e.printStackTrace();
				System.out.println("ArtistPage - Notification Cancel");
			}
		}
		
		//CLICK AND FETCH INFO ABOUT A MEMBER
		public static void clickMember(String text) {
			try {
				wait.until(ExpectedConditions.visibilityOf(artistPageObjects.artistName()));
				
				JavascriptExecutor executor = (JavascriptExecutor)driver;
				executor.executeScript("window.scrollBy(0,800)", "");
				
				List<WebElement> element = artistPageObjects.memberList();
				for (int i = 0; i < element.size(); i++) {
					if (element.get(i).getText().equalsIgnoreCase(text)) {
						element.get(i).click();
						//action.moveToElement(element.get(i)).click().build().perform();
						wait.until(ExpectedConditions.visibilityOf(artistPageObjects.memberInfo()));
						System.out.println(artistPageObjects.memberInfo().getText());
						break;
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
				System.out.println("ArtistPage - Member Profiles");
			}
		}
		
		//NAVIGATE WITHIN HIGHLIGHTS TO FETCH THE HIGHLIGH OF CHOICE AND PERFORM ACTIONS
		public static void fetchHighlights(String choice, String artist) {
			try {
				wait.until(ExpectedConditions.visibilityOf(artistPageObjects.artistName()));
				List<WebElement> element = artistPageObjects.highlightList();
				for (int i = 0; i < (artistPageObjects.highlightList()).size(); i++) {
					WebElement highlightItem = artistPageObjects.highlightList().get(i); //element.get(i);
					String text = highlightItem.getText().toLowerCase();
					
					switch (choice.toLowerCase()) {
					
						//FETCHING NOTICE HIGHLIGHT
						case "notice":
							if (text.contains("notice")) {
								List<WebElement> notices = artistPageObjects.noticeList();
								for(WebElement noticeItem : notices) {
									System.out.println(noticeItem.getText());
								}
								//highlightItem.click();
								return;
							}
							break;
						
						//FETCHING COMMENTS HIGHLIGHT
						case "comments":
							if (text.contains("comments by " + artist.toLowerCase())) {

							    Set<String> seenComments = new LinkedHashSet<>();

							    while (true) {

							        List<WebElement> comments = artistPageObjects.commentsList();
							        int before = seenComments.size();

							        for (WebElement comment : comments) {
							            String c = comment.getText().trim();

							            if (seenComments.add(c)) {   // ONLY NEW COMMENTS GET PRINTED
							                System.out.println(c);
							                System.out.println("---------------");
							            }
							        }

							        // IF NOTHING NEW WAS ADDED → CARAUSEL IS EXHAUSTED
							        if (seenComments.size() == before) {
							            break;
							        }

							        // KEEPS CARAUSEL ARROWS VISIBLE
							        action.moveToElement(artistPageObjects.commentsCarousel()).perform();
							        
							        try {
							            WebElement arrow = artistPageObjects.nextArrow(); // single WebElement
							            if (arrow.isDisplayed() && arrow.isEnabled()) {
							                arrow.click();
							                Thread.sleep(800);
							            } else {
							                break;  // ARROW EXISTS BUT DISABLED
							            }
							        } catch (org.openqa.selenium.NoSuchElementException e) {
							            break;  // ARROR REMOVED -> END OF CARAUSEL
							        }
							    }
							    return;
							}
						    break;
						    
						//FETCHING ARTIST POSTS HIGHLIGHT
						case "artistposts":
							if (text.contains("from " + artist.toLowerCase())) {
								
								try {
					                // SCROLL THE POST INTO VIEW
					                //((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", postItem);

					                // MOVE TO THE ELEMENT AND CLICK
					                action.moveToElement(highlightItem).click().build().perform();
					                	                
					                wait.until(ExpectedConditions.visibilityOfElementLocated(artistPageObjects.postCommentBox));
					                
					                capture.screenShot("latestPost");
					                action.moveToElement(artistPageObjects.postText());
					                System.out.println("Clicked on post: " + (artistPageObjects.postText()).getText());
					                
					            } catch (Exception e) {
					                e.printStackTrace();
					                System.out.println("Failed to click on post: " + highlightItem.getText());
					            }
								break; // EXITS HIGHLIGHT LOOP AFTER GETTING THE FIRST POST
							}
						    break;
						    
						//FETCHING MEDIA-VIDEO HIGHLIGHT
						case "media-video":
							if (text.toLowerCase().contains("video")) {

							    try {
							        JavascriptExecutor js = (JavascriptExecutor) driver;
							        WebElement mainContainer = artistPageObjects.mainScroll();

							        boolean videoClicked = false;
							        int maxScrollAttempts = 50;
							        int scrollAttempts = 0;

							        while (!videoClicked && scrollAttempts < maxScrollAttempts) {

							            // TRY TO FIND THE VIDEO CARD
							            List<WebElement> cards = artistPageObjects.highlightList();
							            for (WebElement card : cards) {
							                if (card.getText().toLowerCase().contains("video")) {
							                    action.moveToElement(card, 10, 10).click().perform();				
							                    
							                    wait.until(ExpectedConditions.visibilityOfElementLocated(artistPageObjects.videoAside));
							                    capture.screenShot("latestVIDEO");
							                    action.moveToElement(artistPageObjects.videoAside()).perform();
							                    System.out.println("VIDEO Opened Successfully");
							                    videoClicked = true;
							                    break;
							                }
							            }

							            if (!videoClicked) {
							                // SCROLLING THE MAIN HIGHLIGHTS CONTAINER SLIGHTLY
							                js.executeScript("arguments[0].scrollTop += 300;", mainContainer);

							                // WAITING FOR REACT TO RENDER NEW CARDS
							                Thread.sleep(400);

							                // CHECK IF SCROLL REACHED THE BOTTOM
							                Long scrollTop = (Long) js.executeScript("return arguments[0].scrollTop;", mainContainer);
							                Long scrollHeight = (Long) js.executeScript("return arguments[0].scrollHeight;", mainContainer);
							                Long clientHeight = (Long) js.executeScript("return arguments[0].clientHeight;", mainContainer);

							                if (scrollTop + clientHeight >= scrollHeight) {
							                    System.out.println("Reached End of Highlights Container. VIDEO Not Found.");
							                    break;
							                }
							                scrollAttempts++;
							            }
							        }

							    } catch (Exception e) {
							        e.printStackTrace();
							        System.out.println("Failed to Click on VIDEO Post");
							    }
							    break; // EXITS HIGHLIGHT LOOP AFTER GETTING THE FIRST VIDEO
							}
						    break;
						    
						//MORE CASES
					}
				}	
			} catch (Exception e) {
				e.printStackTrace();
				System.out.println("ArtistPage - Fetching Highlights");
			}
		}
}
