import org.testng.annotations.BeforeMethod;

public class LoggedInBaseTest extends BaseTest {

    @BeforeMethod
    public void loginBeforeEachTest() {
        loginAsValidUser();
    }
}