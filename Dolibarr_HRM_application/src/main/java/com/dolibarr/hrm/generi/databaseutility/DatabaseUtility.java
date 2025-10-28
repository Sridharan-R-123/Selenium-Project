package com.dolibarr.hrm.generi.databaseutility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

/**
 * @author Sridharan R
 */
public class DatabaseUtility {

	Connection con;

	/**
	 * This method is use to get the DataBase connection by Providing url , username
	 * , password.
	 * 
	 * @param url
	 * @param username
	 * @param password
	 */
	public void getDatabaseConnetion(String url, String username, String password) throws Throwable {
		try {
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			con = DriverManager.getConnection(url, username, password);
		} catch (Exception e) {
		}

	}

	/**
	 * This method is use to Close the DataBase Connection.
	 */

	public void closeDatabaseConnection() {
		try {
			con.close();
		} catch (Exception e) {
		}
	}

	/**
	 * This method is use to get the data from DataBase by passing query.
	 * @param query
	 * @return
	 */
	public ResultSet executeSelectQuery(String query) throws SQLException {
		ResultSet result = null;
		try {
			Statement stat = con.createStatement();
			result = stat.executeQuery(query);
		} catch (Exception e) {
		}

		return result;

	}
	
	/**
	 * This method is use to insert the data to DataBase by passing query .
	 * @param query
	 * @return
	 */

	public int executeNonSelectQuery(String query) {
		int result = 0;
		try {
			Statement stat = con.createStatement();
			result = stat.executeUpdate(query);
		} catch (Exception e) {
		}
		return result;
	}

}
