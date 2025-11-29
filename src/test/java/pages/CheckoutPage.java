package pages;

import org.openqa.selenium.By;

public class CheckoutPage extends BasePage{
    private final By firstName = By.id("first-name");
    private final By lastName = By.id("last-name");
    private final By postal = By.id("postal-code");
    private final By button = By.id("continue");

    public void Information(String first, String last, String code){
        driver.findElement(firstName).sendKeys(first);
        driver.findElement(lastName).sendKeys(last);
        driver.findElement(postal).sendKeys(code);
        click(button);
    }
}
