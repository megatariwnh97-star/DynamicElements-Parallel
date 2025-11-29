package pages;

import org.openqa.selenium.By;

public class CompletePage extends BasePage {

    private final By MessageSuccess = By.xpath("//h2[contains(text(), 'Thank you for your order!')]");

    public String getSuccessMessage() {
        return driver.findElement(MessageSuccess).getText();
    }
}
