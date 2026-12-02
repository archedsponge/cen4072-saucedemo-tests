package edu.fgcu.cen4072;

import java.util.List;
import java.util.Set;
import org.testng.Assert;
import org.testng.annotations.Test;
import static edu.fgcu.cen4072.SauceDemo.*;

public class CartTests extends BrowserTest {
    @Test(description = "16 Cart starts empty")
    public void startsEmpty() {
        cartWith();
        Assert.assertTrue(app.cartNames().isEmpty());
    }

    @Test(description = "17 Backpack appears as a single cart line")
    public void addsOneItem() {
        cartWith(BACKPACK);
        Assert.assertEquals(app.cartNames(), List.of(BACKPACK));
        Assert.assertEquals(app.quantity(BACKPACK), "1");
    }

    @Test(description = "18 Two products update the cart and badge")
    public void addsTwoItems() {
        cartWith(BACKPACK, BIKE_LIGHT);
        Assert.assertEquals(Set.copyOf(app.cartNames()), Set.of(BACKPACK, BIKE_LIGHT));
        Assert.assertEquals(app.cartNames().size(), 2);
        Assert.assertEquals(app.cartCount(), 2);
    }

    @Test(description = "19 Removing one product retains the other")
    public void removesOneItem() {
        cartWith(BACKPACK, BIKE_LIGHT);
        app.removeFromCart(BACKPACK);
        Assert.assertEquals(app.cartNames(), List.of(BIKE_LIGHT));
        Assert.assertEquals(app.cartCount(), 1);
    }

    @Test(description = "20 Continue shopping preserves the cart")
    public void continuesShoppingWithCartIntact() {
        cartWith(BACKPACK);
        app.continueShopping();
        Assert.assertEquals(app.title(), "Products");
        app.openCart();
        Assert.assertEquals(app.cartNames(), List.of(BACKPACK));
    }
}
