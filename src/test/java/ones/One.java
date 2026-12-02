package ones;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.io.FileInputStream;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.medishop.bases.MediShopBase;
import org.medishop.commons.Commons;
import org.openqa.selenium.WebDriver;

public class One extends MediShopBase {


	private static final Logger LOGGER = LogManager.getLogger(One.class);
	

	@BeforeSuite
	public void inits() {
		optbrowser("one");
	}

	@Test
	public void testName() throws Exception {
		LOGGER.info(driver.getCurrentUrl() + " Successfully Loaded!");
//		login.fillTheForm();
//		login.perform_Login("trainer@way2automation.com","way2automation");
//		login.forgot_password("Hellos@gmail.com");
		
		
		
	}
}
