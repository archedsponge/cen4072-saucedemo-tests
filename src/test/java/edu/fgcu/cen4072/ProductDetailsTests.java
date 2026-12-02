package edu.fgcu.cen4072;

import org.testng.Assert;
import org.testng.annotations.Test;
import static edu.fgcu.cen4072.SauceDemo.*;

public class ProductDetailsTests extends BrowserTest {
    @Test(description = "11 Backpack details match the card title")
    public void backpackTitleMatches() {
        app.login();
        String name = app.inventoryItem(BACKPACK).name();
        app.openDetails(BACKPACK);
        Assert.assertEquals(app.details().name(), name);
    }

    @Test(description = "12 Bike Light price matches the inventory")
    public void bikeLightPriceMatches() {
        app.login();
        var price = app.inventoryItem(BIKE_LIGHT).price();
        app.openDetails(BIKE_LIGHT);
        Assert.assertEquals(app.details().price().compareTo(price), 0);
    }

    @Test(description = "13 Bolt T-Shirt description matches the inventory")
    public void shirtDescriptionMatches() {
        app.login();
        String description = app.inventoryItem(BOLT_SHIRT).description();
        Assert.assertFalse(description.isBlank());
        app.openDetails(BOLT_SHIRT);
        Assert.assertEquals(app.details().description(), description);
    }

    @Test(description = "14 Back to products returns to the inventory")
    public void returnsToProducts() {
        app.login();
        app.openDetails(BACKPACK);
        app.backToProducts();
        Assert.assertEquals(app.title(), "Products");
    }

    @Test(description = "15 Adding from details updates the button and cart")
    public void addsFromDetails() {
        app.login();
        app.openDetails(BIKE_LIGHT);
        app.addFromDetails();
        Assert.assertEquals(app.detailsRemoveLabel(), "Remove");
        Assert.assertEquals(app.cartCount(), 1);
    }
}
