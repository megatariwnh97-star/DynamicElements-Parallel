package pages;

import org.openqa.selenium.By;

public class InventoryPage extends BasePage{
    private By backpackAdd = By.id("add-to-cart-sauce-labs-backpack");
    private By cart = By.className("shopping_cart_link");

    public void AddBackPack(){
        click(backpackAdd);
    }

    public void cart(){
        click(cart);
    }
}
