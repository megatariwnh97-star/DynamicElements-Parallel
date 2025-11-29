package pages;

import core.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

public class BasePage {
    protected WebDriver driver; //agar hanya anak BasePage yang bisa menggunakan driver
    protected WebDriverWait wait; //Explicit wait -> untuk aplikasi dinamis dan untuk menunggu elemen muncul

    public BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = DriverManager.getWait();
        PageFactory.initElements(driver,this);
    }

    protected void click(By locator) {
        driver.findElement(locator).click();
    }

    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
}
