package com.dolibarr.hrm.generic.fileutility;

import java.io.FileInputStream;

import java.util.Properties;
/**
 * @author Sridharan R
 * This class consists of method related to property file
 */

public class FileUtility {
	
	/**
	 * This method is use to return the data from property file provided key
	 * @param key
	 * @return
	 * @throws Throwable
	 */
	public String getDataFromPropertyFile(String Key) throws Throwable {
		
		FileInputStream fis = new FileInputStream("./configdata/hrmlogin.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String data= prop.getProperty(Key);
		return data;
	}

}
