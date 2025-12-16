package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactsInfoPage {
	
	WebDriver driver;
	public ContactsInfoPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	

	@FindBy(id="dtlview_Last Name")
	private WebElement lastName;
	
	@FindBy(id="dtlview_Support Start Date")
	private WebElement startDate;
	
	@FindBy(id="dtlview_Support End Date")
	private WebElement endDate;
	
	@FindBy(id="mouseArea_Organization Name")
	private WebElement orgName;
	
	@FindBy(xpath="//span[@class='dvHeaderText']")
	private WebElement header;
	
	public WebElement getHeader() {
		return header;
	}

	public WebElement getStartDate() {
		return startDate;
	}

	public WebElement getEndDate() {
		return endDate;
	}

	public WebElement getOrgName() {
		return orgName;
	}

	public WebElement getLastName() {
		return lastName;
	}
}
