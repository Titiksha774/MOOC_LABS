import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginTest {

    @Test
    public void loginTest() throws InterruptedException {

        // ChromeDriver path, relative to the project folder
        System.setProperty("webdriver.chrome.driver", "lib/chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/login");

        // Using Page Object
        LoginPage lp = new LoginPage(driver);
        lp.enterUsername("tomsmith");
        lp.enterPassword("SuperSecretPassword!");
        lp.clickLogin();

        Thread.sleep(3000);

        if (driver.getCurrentUrl().contains("secure")) {
            System.out.println("Login Test PASSED");
        } else {
            System.out.println("Login Test FAILED");
        }

        driver.quit();
    }
}
