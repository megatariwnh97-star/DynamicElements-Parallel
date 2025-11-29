package pages;

import org.openqa.selenium.By;

public class InventoryPage extends BasePage{
    private final By backpackAdd = By.id("add-to-cart-sauce-labs-backpack");
    private final By cart = By.className("shopping_cart_link");

    public void AddBackPack(){
        click(backpackAdd);
    }

    public void cart(){
        click(cart);
    }
}
