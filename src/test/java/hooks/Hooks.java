package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utility.BrowserDriver;

public class Hooks extends BrowserDriver {

    @Before
    public void setUp() {

        initDriver();
    }

    @After
    public void tearDown() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
