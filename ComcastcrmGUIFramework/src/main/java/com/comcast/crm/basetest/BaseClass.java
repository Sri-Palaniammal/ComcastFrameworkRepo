package com.comcast.crm.basetest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.comcast.crm.generic.databaseutility.DataBaseUtility;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;

public class BaseClass {
	
	public FileUtility fLib=new FileUtility();
	public WebDriverUtility wdu=new WebDriverUtility();
	public DataBaseUtility dLib=new DataBaseUtility();
	public ExcelUtility eu=new ExcelUtility();
	public JavaUtility ju=new JavaUtility();
	public WebDriver driver=null;
	public static WebDriver sdriver=null;
	public LoginPage lp;
	public HomePage hp;	
	
	@BeforeSuite(groups= {"smokeTest","regressionTest"})
	public void configBS() throws Exception {
		//Connect to DB
		System.out.println("Connect to DB");
		dLib.getDbConnection();
		
	}
	//@Parameters("browser")
	@BeforeClass(groups= {"smokeTest","regressionTest"})
	public void configBC(/*String browser*/) throws Exception {
		//Launch Browser
		//String Browser=browser;
		//String Browser=fLib.getDataFromPropertiesFile("Browser");
		String Browser=System.getProperty("browser", fLib.getDataFromPropertiesFile("Browser"));
		if(Browser.contains("chrome")) {
			driver=new ChromeDriver();
		}else if(Browser.contains("firefox")) {
			driver=new FirefoxDriver();
		}else if(Browser.contains("edge")) {
			driver=new EdgeDriver();
		}else {
			driver=new ChromeDriver();
		}
		sdriver=driver;
		UtilityClassObject.setDriver(driver);
		String acBrowser=driver.getTitle();
		System.out.println(acBrowser);
	}
	@BeforeMethod(groups= {"smokeTest","regressionTest"})
	public void configBM() throws Exception {
		//Login to application
		 lp = new LoginPage(driver);
	     hp = new HomePage(driver);
		//String URL=fLib.getDataFromPropertiesFile("url");
		//String UserName=fLib.getDataFromPropertiesFile("username");
		//String PassWord=fLib.getDataFromPropertiesFile("password");
		String URL=System.getProperty("url", fLib.getDataFromPropertiesFile("url"));
		String UserName=System.getProperty("username", fLib.getDataFromPropertiesFile("username"));
		String PassWord=System.getProperty("password", fLib.getDataFromPropertiesFile("password"));
		lp.LoginToAPP(URL,UserName, PassWord);
	}
	@AfterMethod(groups= {"smokeTest","regressionTest"})
	public void configAM() {
		//Logout
		hp.logOut();
	}
	@AfterClass(groups= {"smokeTest","regressionTest"})
	public void configAC() {
		//Close the browser
		driver.quit();
	}
	@AfterSuite(groups= {"smokeTest","regressionTest"})
	public void configAS() throws Exception{
		//Close the DB Connection
		dLib.closeDbconnection();
	}
	

}
