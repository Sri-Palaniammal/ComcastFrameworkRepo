package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreateNewOrganizationsPage {
		
	WebDriver driver;
	public CreateNewOrganizationsPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//Web Elements
	@FindBy(xpath="//input[@name='accountname']")
	private WebElement orgNameEdt;
	
	@FindBy(xpath="//input[@type='button']")
	private WebElement savebtn;
	
	@FindBy(name="industry")
	WebElement industryEdt;
	
	@FindBy(id="phone")
	WebElement Phone;
	
	//Getters
	public WebElement getOrgName() {
		return orgNameEdt;
	}

	public WebElement getSavebtn() {
		return savebtn;
	}
	public WebElement getIndustry() {
		return industryEdt;
	}
	
	//Actions
	public void createOrg(String orgname) {
		orgNameEdt.sendKeys(orgname);
		savebtn.click();
	}

	public void createOrg(String orgname, String industry) {
		orgNameEdt.sendKeys(orgname);
		Select sel=new Select(industryEdt);
		sel.selectByVisibleText(industry);
		savebtn.click();
	}
	public void createNewOrg(String orgname,String phoneno) {
		orgNameEdt.sendKeys(orgname);
		Phone.sendKeys(phoneno);
		savebtn.click();
	}

}
