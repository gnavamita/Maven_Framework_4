package testcase;

import base.BaseTest;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utilities.ReadXLSdata;

public class MyfirstTest extends BaseTest {
    @Test(dataProviderClass = ReadXLSdata.class, dataProvider = "BVTdata")
    public void LoginTest(String username, String password) throws InterruptedException {
        driver.findElement(By.linkText(loc.getProperty("sign_in_button"))).click();
        Thread.sleep(2000);
        driver.findElement(By.id(loc.getProperty("email_field"))).sendKeys(username);
        driver.findElement(By.xpath(loc.getProperty("next_button"))).click();
        Thread.sleep(4000);
        driver.findElement(By.id(loc.getProperty("pwd_field"))).sendKeys(password);
        driver.findElement(By.xpath(loc.getProperty("login_nxt_button"))).click();
    }



}


