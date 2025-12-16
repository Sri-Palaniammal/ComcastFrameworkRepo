package com.comcast.crm.generic.webdriverutility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	public int getRandomNumber() {
		Random random=new Random();
		int randomint=random.nextInt(5000);
		return randomint;
	}
	
	public String getSystemDateYYYYMMDD() {
		Date sysdate=new Date();
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
		String date=sdf.format(sysdate);
		return date;
	}
	
	public String getRequiredDateYYYYMMDD(int days) {
		
		/*SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd");
		Calendar cal=sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH,days);
		String enddate=sim.format(cal.getTime());
		return enddate;*/
		
		 SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd");
		    Calendar cal = Calendar.getInstance();
		    cal.add(Calendar.DAY_OF_MONTH, days);  
		    return sim.format(cal.getTime());
	}
}
