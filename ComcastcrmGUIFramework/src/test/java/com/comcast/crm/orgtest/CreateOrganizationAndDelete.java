package com.comcast.crm.orgtest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectrepositoryutility.CreateNewOrganizationsPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;

public class CreateOrganizationAndDelete {
	public static void main(String[] args) throws Throwable {
		FileUtility fu=new FileUtility();
		JavaUtility ju=new JavaUtility();
		ExcelUtility eu=new ExcelUtility();
		WebDriverUtility wdu=new WebDriverUtility();
		
		String Browser=fu.getDataFromPropertiesFile("Browser");
		String URL=fu.getDataFromPropertiesFile("url");
		String UserName=fu.getDataFromPropertiesFile("username");
		String PassWord=fu.getDataFromPropertiesFile("password");

		//Read data from excel File
		String org_name=eu.getDataFromExcel("org", 10, 2)+ju.getRandomNumber();
		
		WebDriver driver=null;
		
		if(Browser.contains("chrome")) {
			driver=new ChromeDriver();
		}else if(Browser.contains("firefox")) {
			driver=new FirefoxDriver();
		}else if(Browser.contains("edge")) {
			driver=new EdgeDriver();
		}else {
			driver=new ChromeDriver();
		}
		//driver.manage().window().maximize();
		wdu.waitPageToLoad(driver);
		
		//Login to application
		LoginPage lp=new LoginPage(driver);
		lp.LoginToAPP(URL,UserName, PassWord);    
		//Navigate to Organization module
		HomePage hp=new HomePage(driver);
		
		hp.getOrgLink().click();
		
		//Click on Create Organization button
		OrganizationsPage op=new OrganizationsPage(driver);
		
		op.getCreateneworg().click();
		
		//Enter the details and create new Organization
		CreateNewOrganizationsPage cnop=new CreateNewOrganizationsPage(driver);
		
		cnop.createOrg(org_name);
//		
//		//Verify Organization name in header of the message
		OrganizationInfoPage oip=new OrganizationInfoPage(driver);
		
		String header=oip.getHeaderMsg().getText();
		if(header.contains(org_name)) {
			System.out.println("Test Case Pass");
		}else
		{
			System.out.println("Test Case Fail");
		}
//		
		//Go Back to Organization page 
		hp.getOrgLink().click();
		op.getSearchOrg().sendKeys(org_name);
		wdu.select(op.getSearchDD(),"Organization Name");
		op.getSearchbtn().click();
		
		
		//Finding Dynamic element
		driver.findElement(By.xpath("//a[text()='"+org_name+"']/../../td[8]/a[text()='del']")).click();
		driver.switchTo().alert().accept();
		
//		//Logout
		hp.logOut();
		
		driver.quit();

	}

}
