package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationsPage {
	
	WebDriver driver;
	public OrganizationsPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//img[@src='themes/softed/images/btnL3Add.gif']")
	private WebElement createneworg;
	
	@FindBy(className="txtBox")
	private WebElement searchOrg;
	
	@FindBy(name="search_field")
	WebElement searchDD;
	
	@FindBy(xpath="//input[@name='submit']")
	WebElement searchbtn;
	
	public WebElement getSearchbtn() {
		return searchbtn;
	}

	public WebElement getSearchOrg() {
		return searchOrg;
	}

	public WebElement getCreateneworg() {
		return createneworg;
	}

	public WebElement getSearchDD() {
		return searchDD;
	}

}
