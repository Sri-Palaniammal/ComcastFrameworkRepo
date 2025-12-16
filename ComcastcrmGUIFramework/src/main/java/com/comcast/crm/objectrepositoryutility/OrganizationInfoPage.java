package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class OrganizationInfoPage {
	
	WebDriver driver;
	//Constructor
	public OrganizationInfoPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(className="dvHeaderText")
	private WebElement headerMsg;
	
	@FindBy(id="dtlview_Organization Name")
	WebElement orgName;
	
	@FindBy(id="dtlview_Phone")
	WebElement phone;
	
	@FindBy(id="dtlview_Industry")
	WebElement industry;
	
	@FindBy(partialLinkText="Contact")
	private WebElement contact;
	
	@FindBy(xpath="//img[@src='themes/softed/images/Home.PNG']")
	private WebElement home;
	
	public WebElement getHome() {
		return home;
	}

	public WebElement getContact() {
		return contact;
	}

	public WebElement getIndustry() {
		return industry;
	}

	public WebElement getOrgName() {
		return orgName;
	}

	public WebElement getPhone() {
		return phone;
	}

	public WebElement getHeaderMsg() {
		return headerMsg;
	}
	
}
