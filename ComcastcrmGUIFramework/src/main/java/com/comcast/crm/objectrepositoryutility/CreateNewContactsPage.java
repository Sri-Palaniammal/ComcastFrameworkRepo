package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class CreateNewContactsPage {
    
	WebDriver driver;
	public CreateNewContactsPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	WebDriverUtility wdu=new WebDriverUtility();
	@FindBy(name="lastname")
	private WebElement lastname;
	
	@FindBy(xpath="//img[@src='themes/softed/images/select.gif']")
	private WebElement addorg;
	
	@FindBy(name="support_start_date")
	private WebElement startdate;
	
	@FindBy(name="support_end_date")
	private WebElement enddate;
	
	@FindBy(xpath="//input[contains(@title,'Save')]")
	private WebElement savebtn;
	
	@FindBy(name="search_text")
	private WebElement searchTextArea;
	
	public WebElement getLastname() {
		return lastname;
	}

	public WebElement getAddorg() {
		return addorg;
	}

	public WebElement getStartdate() {
		return startdate;
	}

	public WebElement getEnddate() {
		return enddate;
	}
	
	public void createContact(String lastName) {
		lastname.sendKeys(lastName);
		savebtn.click();
	}
	public void createContact(String lastName, String startDate, String endDate) {
		lastname.sendKeys(lastName);
		startdate.clear();
		startdate.sendKeys(startDate);
		enddate.clear();
		enddate.sendKeys(endDate);
		savebtn.click();
	}
	public void createContact(String lastName, String orgName) {
		lastname.sendKeys(lastName);
		addorg.click();
		wdu.switchToTabOnURL(driver, "Accounts&action");
		AddOrganizationsPage aop=new AddOrganizationsPage(driver);
		aop.insertOrg(orgName);
		wdu.switchToTabOnURL(driver, "Contacts&action");
		savebtn.click();
	}
}
