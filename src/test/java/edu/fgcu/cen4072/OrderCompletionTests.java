package edu.fgcu.cen4072;

import org.testng.Assert;
import org.testng.annotations.Test;
import static edu.fgcu.cen4072.SauceDemo.BACKPACK;

public class OrderCompletionTests extends BrowserTest {
    @Test(description = "31 Finish opens order confirmation")
    public void opensConfirmation() {
        completeAnOrder();
        Assert.assertEquals(app.path(), "/checkout-complete.html");
    }

    @Test(description = "32 Confirmation displays a success message")
    public void displaysSuccessMessage() {
        completeAnOrder();
        Assert.assertEquals(app.confirmation(), "Thank you for your order!");
    }

    @Test(description = "33 Successful checkout clears the cart badge")
    public void clearsCartBadge() {
        completeAnOrder();
        Assert.assertFalse(app.badgeVisible());
    }

    @Test(description = "34 Back Home reopens Products")
    public void backHomeOpensProducts() {
        completeAnOrder();
        app.backHome();
        Assert.assertEquals(app.title(), "Products");
    }

    @Test(description = "35 Purchased items are gone from the cart")
    public void clearsCartContents() {
        completeAnOrder();
        app.openCart();
        Assert.assertTrue(app.cartNames().isEmpty());
    }

    private void completeAnOrder() {
        overviewWith(BACKPACK);
        app.finish();
    }
}
