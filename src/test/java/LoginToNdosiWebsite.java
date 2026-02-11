import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginToNdosiWebsite {

    WebDriver driver;

    @Test
    public void loginWithValidCredentials() {

        driver = new ChromeDriver();
        driver.get("https://ndosisimplifiedautomation.vercel.app/");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[3]/button/span[2]")).click();
        driver.findElement(By.id("login-email")).sendKeys("siphosethufeni21@gmail.com");
        driver.findElement(By.id("login-password")).sendKeys("Sethu1998@");
        driver.findElement(By.id("login-submit")).click();
        driver.findElement(By.xpath("//*[@id=\"app-main-content\"]/section/div[1]/h2"));
        driver.findElement(By.id("successMessage")).getText().contains("successful");


    }


}



