package com.comcast.crm.generic.fileutility;

import java.io.FileInputStream;
import java.util.Properties;

public class FileUtility {
	public String getDataFromPropertiesFile(String key) throws Exception {
		
		FileInputStream f1=new FileInputStream("./configAppData/commondata.properties");
		
		Properties pro=new Properties();
		pro.load(f1);
		String data=pro.getProperty(key);
		
		return data;
		
	}
}
