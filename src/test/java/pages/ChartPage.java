package pages;

import org.openqa.selenium.By;

public class ChartPage extends BasePage{
    private final By checkout = By.id("checkout");
    public void setCheckout(){
        click(checkout);
    }
}
