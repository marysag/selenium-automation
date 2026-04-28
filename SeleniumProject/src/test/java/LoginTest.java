import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;







 SS s s S s
public class LoginTest {
    public static void main(String[] args) {

        // Chrome driver setup
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        // Siteye git
        driver.get("https://opensource-demo.orangehrmlive.com");

        // Username yaz
        driver.findElement(By.name("username")).sendKeys("Admin");

        // Password yaz
        driver.findElement(By.name("password")).sendKeys("admin123");

        // Login butonuna tıkla
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        // Sonucu göster
        System.out.println("Login successful!");

        // Tarayıcıyı kapat
        driver.quit();
    }

















}