package stepdefinitions;
import base.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	@Before
    public void setUp() {
        BaseClass.initializeBrowser();
    }

    @After
    public void tearDown() {
        BaseClass.tearDown();
    }
}
