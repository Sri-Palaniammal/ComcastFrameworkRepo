package com.comcast.crm.contacttest;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.objectrepositoryutility.ContactsInfoPage;
import com.comcast.crm.objectrepositoryutility.ContactsPage;
import com.comcast.crm.objectrepositoryutility.CreateNewContactsPage;
import com.comcast.crm.objectrepositoryutility.CreateNewOrganizationsPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;
public class CreateContactTest extends BaseClass {
	@Test(groups="smokeTest")
	public void createContactTest() throws Exception{
		//Random integer
		String lastName=eu.getDataFromExcel("contact", 1, 2)+ju.getRandomNumber();
		
		//Navigate to Contact module
		hp.getContactLink().click();
		
		//Click on Create Contact button
		ContactsPage cp=new ContactsPage(driver);
		cp.getCreatecontact().click();
		
		//Enter the details and create new Organization
		CreateNewContactsPage cncp=new CreateNewContactsPage(driver);
		cncp.createContact(lastName);
		
		//Verify contact last name
		ContactsInfoPage cip=new ContactsInfoPage(driver);
		String actHeader=cip.getHeader().getText();
		boolean status=actHeader.contains(lastName);
		Assert.assertEquals(true, status);
		String acLastName=cip.getLastName().getText();
		SoftAssert assObj=new SoftAssert();
		assObj.assertEquals(lastName, acLastName);
	}

	@Test
	public void createContactWithSupportDateTest() throws Exception{
		
		String last_Name=eu.getDataFromExcel("contact", 1, 2)+ju.getRandomNumber();
		String acdate=ju.getSystemDateYYYYMMDD();
		String dateRequires=ju.getRequiredDateYYYYMMDD(30);
		hp.getContactLink().click();
		
		ContactsPage cp=new ContactsPage(driver);
		cp.getCreatecontact().click();
				
		//Enter the details and create new Organization
		CreateNewContactsPage cncp=new CreateNewContactsPage(driver);
		cncp.createContact(last_Name, acdate, dateRequires);
		
		
		//Verify Start date and end date
		ContactsInfoPage cip=new ContactsInfoPage(driver);
		String startdate=cip.getStartDate().getText();
		String enddate=cip.getEndDate().getText();		
		if(startdate.equals(acdate)&& enddate.equals(dateRequires)) {
			System.out.println("Create Contact with SupportDate Test Case Pass");
		}else
			System.out.println("Create Contact with SupportDate Test Case Fail");
	}
	
	@Test
	public void createContactWithOrgTest() throws Exception {
		String last_Name=eu.getDataFromExcel("contact", 7, 3)+ju.getRandomNumber();
		String org_name=eu.getDataFromExcel("contact", 7, 2)+ju.getRandomNumber();
		
		HomePage hp=new HomePage(driver);
		hp.getOrgLink().click();
		
		//Click on Create Organization button
		OrganizationsPage op=new OrganizationsPage(driver);
		op.getCreateneworg().click();
		
		//Enter the details and create new Organization
		CreateNewOrganizationsPage cnop=new CreateNewOrganizationsPage(driver);
		cnop.createOrg(org_name);
		
		OrganizationInfoPage oip=new OrganizationInfoPage(driver);
		
		String header=oip.getHeaderMsg().getText();
		if(header.contains(org_name)) {
			System.out.println("Create Organization Test Case Pass");
		}else
		{
			System.out.println("Create Organization Test Case Fail");
		}

				
		//Navigate to Contact module
		
		hp.getContactLink().click();
		
		//Click on Create Contact button
		ContactsPage cp=new ContactsPage(driver);
		cp.getCreatecontact().click();
		
		//Enter the details and create new Organization
		CreateNewContactsPage cncp=new CreateNewContactsPage(driver);
		cncp.createContact(last_Name, org_name);
		
		//Verify contact last name
		String acLastName=driver.findElement(By.id("dtlview_Last Name")).getText();
		String acorgname=driver.findElement(By.id("mouseArea_Organization Name")).getText();
		if(acLastName.equals(last_Name) && acorgname.trim().equals(org_name)) {
			System.out.println("Create contact with Organizations Test Case Pass");
		}else
		{
			System.out.println("Create contact with Organizations Test Case Fail");
		}
	}
}
