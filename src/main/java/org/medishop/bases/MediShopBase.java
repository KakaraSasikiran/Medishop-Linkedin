package org.medishop.bases;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.medishop.commons.Commons;
import org.medishop.pages.MedishopLogin;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.bidi.log.LogLevel;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class MediShopBase {

	private static final Logger LOGGER = LogManager.getLogger(MediShopBase.class);
	private Properties properties;
	private FileInputStream fileInputStream;
	public WebDriver driver;
	public MedishopLogin login;

	private Properties getPropertiesData(String fileString) {
		properties = new Properties();
		try {
			fileInputStream = new FileInputStream(
					System.getProperty("user.dir") + "/resources/" + fileString + ".properties");
			try {
				properties.load(fileInputStream);
				LOGGER.info(fileString + "Property File Loaded!");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return properties;
	}

	public WebDriver commondDrivers(WebDriver driver) {
		login = new MedishopLogin(driver);
		return driver;
	}

	public WebDriver optbrowser(String fileString) {
		if (getPropertiesData(fileString).getProperty("browser").toLowerCase().equals("chrome")) {
			driver = new ChromeDriver();
			LOGGER.info("Chrome Driver Activated");
		} else if (getPropertiesData(fileString).getProperty("browser").toLowerCase().equals("firefox")) {
			driver = new FirefoxDriver();
			LOGGER.info("Firefoxs Driver Activated");
		} else if (getPropertiesData(fileString).getProperty("browser").toLowerCase().equals("edge")) {
			driver = new EdgeDriver();
			LOGGER.info("Edge Driver Activated");
		} else {
			System.err.println("Please check properly!");
		}
		driver.get(getPropertiesData(fileString).getProperty("url") + "MediShopWebApp/login.html");
		commondDrivers(driver);
		return driver;
	}

}
