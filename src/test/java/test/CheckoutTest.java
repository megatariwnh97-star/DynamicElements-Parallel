package test;

import core.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class CheckoutTest extends BaseTest {
    @Test
    public void testSuccessCheckout(){
        LoginPage login = new LoginPage();
        InventoryPage inventory = new InventoryPage();
        ChartPage cart = new ChartPage();
        CheckoutPage info = new CheckoutPage();
        OverviewPage overview = new OverviewPage();
        CompletePage Complete = new CompletePage();

        login.setLoginButton("standard_user", "secret_sauce");
        inventory.AddBackPack();
        inventory.cart();
        cart.setCheckout();
        info.Information("Mega", "Handani", "44416");
        overview.finish();

        Assert.assertEquals(Complete.getSuccessMessage(), "Thank you for your order!");
    }

    @Test
    public void testSuccessCheckout1(){
        LoginPage login = new LoginPage();
        InventoryPage inventory = new InventoryPage();
        ChartPage cart = new ChartPage();
        CheckoutPage info = new CheckoutPage();
        OverviewPage overview = new OverviewPage();
        CompletePage Complete = new CompletePage();

        login.setLoginButton("standard_user", "secret_sauce");
        inventory.AddBackPack();
        inventory.cart();
        cart.setCheckout();
        info.Information("Me", "Hand", "44417");
        overview.finish();

        Assert.assertEquals(Complete.getSuccessMessage(), "Thank you for your order!");
    }

    @Test
    public void testSuccessCheckout3(){
        LoginPage login = new LoginPage();
        InventoryPage inventory = new InventoryPage();
        ChartPage cart = new ChartPage();
        CheckoutPage info = new CheckoutPage();
        OverviewPage overview = new OverviewPage();
        CompletePage Complete = new CompletePage();

        login.setLoginButton("standard_user", "secret_sauce");
        inventory.AddBackPack();
        inventory.cart();
        cart.setCheckout();
        info.Information("Ega", "dani", "444");
        overview.finish();

        Assert.assertEquals(Complete.getSuccessMessage(), "Thank you for your order!");
    }
}
