package com.dolibarr.hrm.generic.webdriverutility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

/**
 * @author Sridharan R
 * This class contains Methods for getSystemData Randomnumbers getRequiredSystemDate
 */
public class JavaUtility {

	/**
	 * This method use to give ramdom numbers to required data.
	 * @return
	 */
	public int getRandomNumber() {
		Random random = new Random();
		int randomNum = random.nextInt(1000);
		return randomNum;
	}

	/**
	 * This method use to get the Current System Date
	 * @return
	 */

	public String getSystemDate() {
		Date date = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		String data = sdf.format(date);
		return data;
	}

	/**
	 * This method use to get the  System Date for respective days
	 * @param days
	 * @return
	 */
	public String getRequiredDate(int days) {
		Date date = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
		sdf.format(date);
		Calendar cal = sdf.getCalendar();
		cal.getInstance();
		cal.add(Calendar.DAY_OF_MONTH, days);
		String requireddate = sdf.format(cal.getTime());

		return requireddate;
	}
	
//	 public String getDateForCalendar(int days) {
//		 SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
//	        Calendar cal = Calendar.getInstance();
//	        cal.add(Calendar.DAY_OF_MONTH, days);
//	        String getdatefromcalender = sdf.format(cal.getTime());
//	        return getdatefromcalender;
//	    }

}
