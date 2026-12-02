package edu.fgcu.cen4072;

import java.math.BigDecimal;
import java.util.Set;
import org.testng.Assert;
import org.testng.annotations.Test;
import static edu.fgcu.cen4072.SauceDemo.*;

public class CheckoutOverviewTests extends BrowserTest {
    @Test(description = "26 Both selected items appear at checkout")
    public void showsBothItems() {
        overviewWith(BACKPACK, BIKE_LIGHT);
        Assert.assertEquals(Set.copyOf(app.cartNames()), Set.of(BACKPACK, BIKE_LIGHT));
        Assert.assertEquals(app.cartNames().size(), 2);
    }

    @Test(description = "27 Overview displays quantity one")
    public void showsItemQuantity() {
        overviewWith(BACKPACK);
        Assert.assertEquals(app.quantity(BACKPACK), "1");
    }

    @Test(description = "28 Subtotal equals the two line totals")
    public void subtotalMatchesLines() {
        overviewWith(BACKPACK, BIKE_LIGHT);
        var lines = app.lineTotals();
        Assert.assertEquals(lines.size(), 2);
        BigDecimal expected = lines.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        Assert.assertEquals(app.subtotal().compareTo(expected), 0,
                "Expected subtotal " + expected + ", got " + app.subtotal());
    }

    @Test(description = "29 Total equals subtotal plus tax")
    public void totalIncludesTax() {
        overviewWith(BACKPACK);
        BigDecimal expected = app.subtotal().add(app.tax());
        Assert.assertEquals(app.total().compareTo(expected), 0,
                "Expected total " + expected + ", got " + app.total());
    }

    @Test(description = "30 Payment and shipping summaries are shown")
    public void showsPaymentAndShipping() {
        overviewWith(BACKPACK);
        Assert.assertFalse(app.payment().isBlank());
        Assert.assertFalse(app.shipping().isBlank());
    }
}
