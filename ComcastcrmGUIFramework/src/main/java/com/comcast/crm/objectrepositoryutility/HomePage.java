package com.comcast.crm.objectrepositoryutility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	
	WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}	
	
	@FindBy(linkText="Organizations")
	private WebElement orgLink; 

	@FindBy(xpath="(//a[text()='Contacts'])[1]")
	private WebElement contactLink;
	
	@FindBy(linkText="More")
	private WebElement moreLink;

	@FindBy(linkText="Campaigns")
	private WebElement campaignLink;
	
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement adminimg;
	
	@FindBy(linkText="Sign Out")
	private WebElement signOutLink;

	public WebElement getMoreLink() {
		return moreLink;
	}

	public WebElement getAdminimg() {
		return adminimg;
	}

	public WebElement getSignOutLink() {
		return signOutLink;
	}

	public WebElement getCampaignLink() {
		return campaignLink;
	}

	
	public WebElement getOrgLink() {
		return orgLink;
	}

	public WebElement getContactLink() {
		return contactLink;
	}
	
	public void navigateToCampaignPage() {
		Actions action=new Actions(driver);
		action.moveToElement(moreLink).click().perform();
		campaignLink.click();
	}
	
	public void logOut() {
		Actions action=new Actions(driver);
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(2));
		action.moveToElement(adminimg).click().perform();
		wait.until(ExpectedConditions.visibilityOf(signOutLink));
		signOutLink.click();
	}
}
