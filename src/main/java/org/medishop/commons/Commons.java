package org.medishop.commons;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.medishop.pages.MedishopLogin;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Commons {

	public WebDriver driver;
	public WebDriverWait wait;
	public static final Logger LOGGER = LogManager.getLogger(Commons.class);
	public Commons(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(5000));
		PageFactory.initElements(driver, this);
	}
	
}
