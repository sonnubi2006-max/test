package automation;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VitimexTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.get("https://vitimex.com.vn/");

        driver.manage().window().maximize();

        Thread.sleep(2000);

        // click đăng ký
        driver.findElement(By.linkText("Đăng ký")).click();

        Thread.sleep(2000);

        driver.quit();
    }
}