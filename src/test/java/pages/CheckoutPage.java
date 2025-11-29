package pages;

import org.openqa.selenium.By;

public class CheckoutPage extends BasePage{
    private By firstName = By.id("first-name");
    private By lastName = By.id("last-name");
    private By postal = By.id("postal-code");
    private By button = By.id("continue");

    public void Information(String first, String last, String code){
        driver.findElement(firstName).sendKeys(first);
        driver.findElement(lastName).sendKeys(last);
        driver.findElement(postal).sendKeys(code);
        click(button);
    }
}
