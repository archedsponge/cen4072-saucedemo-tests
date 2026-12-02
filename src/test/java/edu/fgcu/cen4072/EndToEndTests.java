package edu.fgcu.cen4072;

import java.util.List;
import java.util.Set;
import org.testng.Assert;
import org.testng.annotations.Test;
import static edu.fgcu.cen4072.SauceDemo.*;

public class EndToEndTests extends BrowserTest {
    @Test(description = "36 Complete a one-item order from login")
    public void buysOneProduct() {
        overviewWith(BACKPACK);
        Assert.assertEquals(app.cartNames(), List.of(BACKPACK));
        finishAndConfirm();
    }

    @Test(description = "37 Buy products added from two different pages")
    public void buysItemsFromInventoryAndDetails() {
        app.login();
        app.addFromInventory(BACKPACK);
        app.openDetails(BIKE_LIGHT);
        app.addFromDetails();
        app.openCart();
        app.startCheckout();
        app.submitValidInformation();
        Assert.assertEquals(Set.copyOf(app.cartNames()), Set.of(BACKPACK, BIKE_LIGHT));
        Assert.assertEquals(app.cartNames().size(), 2);
        finishAndConfirm();
    }

    @Test(description = "38 Finish checkout after removing one of two items")
    public void buysRemainingItemAfterRemoval() {
        cartWith(BACKPACK, BIKE_LIGHT);
        app.removeFromCart(BACKPACK);
        app.startCheckout();
        app.submitValidInformation();
        Assert.assertEquals(app.cartNames(), List.of(BIKE_LIGHT));
        finishAndConfirm();
    }

    @Test(description = "39 Recover from missing ZIP and complete checkout")
    public void correctsCheckoutErrorAndFinishes() {
        informationWith(BACKPACK);
        app.submitInformation("Alex", "Test", "");
        Assert.assertTrue(app.error().contains("Postal Code is required"));
        app.submitValidInformation();
        finishAndConfirm();
    }

    @Test(description = "40 Sign back in after checkout with an empty cart")
    public void logsBackInAfterAnOrder() {
        overviewWith(BACKPACK);
        finishAndConfirm();
        app.logout();
        app.login();
        Assert.assertEquals(app.title(), "Products");
        app.openCart();
        Assert.assertTrue(app.cartNames().isEmpty());
    }

    private void finishAndConfirm() {
        app.finish();
        Assert.assertEquals(app.confirmation(), "Thank you for your order!");
    }
}
