package edu.fgcu.cen4072;

import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Test;
import static edu.fgcu.cen4072.SauceDemo.BACKPACK;

public class CheckoutInformationTests extends BrowserTest {
    @Test(description = "21 Complete information opens checkout overview")
    public void acceptsValidInformation() {
        informationWith(BACKPACK);
        app.submitValidInformation();
        Assert.assertEquals(app.title(), "Checkout: Overview");
    }

    @Test(description = "22 Checkout requires a first name")
    public void requiresFirstName() {
        informationWith(BACKPACK);
        app.submitInformation("", "Test", "33965");
        Assert.assertTrue(app.error().contains("First Name is required"));
    }

    @Test(description = "23 Checkout requires a last name")
    public void requiresLastName() {
        informationWith(BACKPACK);
        app.submitInformation("Alex", "", "33965");
        Assert.assertTrue(app.error().contains("Last Name is required"));
    }

    @Test(description = "24 Checkout requires a postal code")
    public void requiresPostalCode() {
        informationWith(BACKPACK);
        app.submitInformation("Alex", "Test", "");
        Assert.assertTrue(app.error().contains("Postal Code is required"));
    }

    @Test(description = "25 Cancel returns to the cart with items")
    public void cancelPreservesCart() {
        informationWith(BACKPACK);
        app.cancelInformation();
        Assert.assertEquals(app.title(), "Your Cart");
        Assert.assertEquals(app.cartNames(), List.of(BACKPACK));
    }
}
