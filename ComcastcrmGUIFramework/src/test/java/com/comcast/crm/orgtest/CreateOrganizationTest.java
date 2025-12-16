package com.comcast.crm.orgtest;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.objectrepositoryutility.CreateNewOrganizationsPage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;

@Listeners(com.comcast.crm.listenerutility.ListImpClass.class)
public class CreateOrganizationTest extends BaseClass {
	@Test(groups="smokeTest")
	public void createOrganizationTest() throws Throwable {
		
		UtilityClassObject.getTest().log(Status.INFO, "Read Data from excel");
		//Read data from excel File
		String org_name=eu.getDataFromExcel("org", 1, 2)+ju.getRandomNumber();
		wdu.waitPageToLoad(driver);	     
		
		//Navigate to Organization module
		UtilityClassObject.getTest().log(Status.INFO, "Navigate to Org Page");
		hp.getOrgLink().click();
		
		//Click on Create Organization button
		OrganizationsPage op=new OrganizationsPage(driver);
		UtilityClassObject.getTest().log(Status.INFO, "NAvigate to Create Org Page");
		op.getCreateneworg().click();
		
		//Enter the details and create new Organization
		UtilityClassObject.getTest().log(Status.INFO, "Create a New Org");
		CreateNewOrganizationsPage cnop=new CreateNewOrganizationsPage(driver);
		cnop.createOrg(org_name);
		
		
		UtilityClassObject.getTest().log(Status.INFO, org_name+"==>Org Created");
		//Verify Organization name in header of the message
		OrganizationInfoPage oip=new OrganizationInfoPage(driver);
		
		String header=oip.getHeaderMsg().getText();
		if(header.contains(org_name)) {
			System.out.println("Create Organization Test Case Pass");
		}else
		{
			System.out.println("Create Organization Test Case Fail");
		}
	}
	
	@Test
	public void createOrganizationWithPhoneNumberTest() throws Exception {
		String org_name=eu.getDataFromExcel("org", 7, 2)+ju.getRandomNumber();
		String phone=eu.getDataFromExcel("org", 7, 3);
		
		//Navigate to Organization module
		hp.getOrgLink().click();
				
		//Click on Create Organization button
		OrganizationsPage op=new OrganizationsPage(driver);
		op.getCreateneworg().click();
				
		//Enter the details and create new Organization
		CreateNewOrganizationsPage cnop=new CreateNewOrganizationsPage(driver);
		cnop.createNewOrg(org_name, phone);
		
		//Verify Organization Name info and phone number Expected result
		OrganizationInfoPage oip=new OrganizationInfoPage(driver);
		String acOrgName=oip.getOrgName().getText();
		String acphone=oip.getPhone().getText();
		if(acOrgName.equals(org_name)&&acphone.equals(phone))
			System.out.println("create Organization With PhoneNumber Test Case Pass");
			else
				System.out.println("create Organization With PhoneNumber Test Case Fail");
	}
	
	@Test
	public void createOrganizationWithIndustryTest() throws Exception {
		String org_name=eu.getDataFromExcel("org", 4, 2)+ju.getRandomNumber();
		String industry=eu.getDataFromExcel("org", 4, 3);
		
		hp.getOrgLink().click();
		
		//Click on Create Organization button
		OrganizationsPage op=new OrganizationsPage(driver);
		op.getCreateneworg().click();
		
		CreateNewOrganizationsPage cnop=new CreateNewOrganizationsPage(driver);
		cnop.createOrg(org_name, industry);
		
		
		//Verify Organization name in header of the message
		OrganizationInfoPage oip=new OrganizationInfoPage(driver);
		String header=oip.getHeaderMsg().getText();
		String acOrgName=oip.getOrgName().getText();
		String acindustry=oip.getIndustry().getText();
		if(header.contains(org_name)&& acOrgName.equals(org_name)&&acindustry.equals(industry)) {
			System.out.println("create Organization With Industry Test Case Pass");
		}else
		{
			System.out.println("create Organization With Industry Test Case Fail");
		}
		
	}
}
