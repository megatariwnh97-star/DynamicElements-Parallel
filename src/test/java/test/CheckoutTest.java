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
        inventory.AddBackPack();;
        inventory.cart();
        cart.setCheckout();
        info.Information("Mega", "Handani", "44416");
        overview.finish();

        Assert.assertEquals(Complete.getSuccessMessage(), "Thank you for your order!");
    }
}
