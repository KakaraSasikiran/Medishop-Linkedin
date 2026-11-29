package ones;

import org.testng.annotations.Test;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class One {

	private static final Logger LOGGER = LogManager.getLogger(One.class);
	@Test
	public void testName() throws Exception {
		LOGGER.info("Hellos");
	}
}
