package com.comcast.crm.objectrepositoryutility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
/**
 * @author Shree
 * 
 * Contains Login page elements and business lib like login
 * 
 */

public class LoginPage { //-->Rule-1 Create a separate java class
	
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//Rule2.Object Creation
	@FindBy(name="user_name")
	private WebElement usernameEdt;
	
	@FindBy(name="user_password")
	private WebElement passwordEdt;
	
	@FindBy(id="submitButton")
	private WebElement loginbtn;
	//Rule-3 Object Initialization
	
		//Rule-4 Object Encapsulation

	public WebElement getUserName() {
		return usernameEdt;
	}

	public WebElement getPassword() {
		return passwordEdt;
	}

	public WebElement getLoginbtn() {
		return loginbtn;
	}
	
	//Rule-5 Provide Action
	/**
	 * Login to application based on url, username and Password
	 * @param url
	 * @param username
	 * @param password
	 */
	
	public void LoginToAPP(String url,String username,String password) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		driver.get(url);
		usernameEdt.sendKeys(username);
		passwordEdt.sendKeys(password);
		loginbtn.click();
	}
	
	
	
	
	
	
}
