package com.comcast.crm.generic.webdriverutility;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {

	public void waitPageToLoad(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	
	public void waitForElementToLoad(WebDriver driver, WebElement element) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void switchToTabOnURL(WebDriver driver, String partialURL) {
		Set<String> windows = driver.getWindowHandles();
		Iterator<String> it=windows.iterator();
		
		while(it.hasNext()) {
			String WindowId=it.next();
			driver.switchTo().window(WindowId);
			String acturl=driver.getCurrentUrl();
			if(acturl.contains(partialURL))
				break;
		}
	}
		
		public void switchToTabOnTitle(WebDriver driver, String partialTitle) {
			Set<String> windows = driver.getWindowHandles();
			Iterator<String> it=windows.iterator();
			
			while(it.hasNext()) {
				String WindowId=it.next();
				driver.switchTo().window(WindowId);
				String acttitle=driver.getTitle();
				if(acttitle.contains(partialTitle))
					break;
			}
		}
		
		public void switchToFrame(WebDriver driver, int index) {
			 driver.switchTo().frame(index);	
		}
		
		public void switchToFrame(WebDriver driver, String nameID) {
			driver.switchTo().frame(nameID);
		}
		
		public void switchToFrame(WebDriver driver, WebElement element) {
			driver.switchTo().frame(element);
		}
		
		public void switchToAlertandAccept(WebDriver driver)
		{
			driver.switchTo().alert().accept();
		}
		
		public void switchToAlertandCancel(WebDriver driver)
		{
			driver.switchTo().alert().dismiss();
		}
		
		public void select(WebElement element,String text) {
			Select sel=new Select(element);
			sel.selectByVisibleText(text);
		}
		
		public void select(WebElement element,int num) {
			Select sel=new Select(element);
			sel.selectByIndex(num);
		}
		
		public void mouseMoveToElement(WebDriver driver, WebElement element) {
			Actions action=new Actions(driver);
			action.moveToElement(element).perform();
		}
		
		public void doubleclick(WebDriver driver, WebElement element) {
			Actions action=new Actions(driver);
			action.doubleClick(element).perform();
		}
}
