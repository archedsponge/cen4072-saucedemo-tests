package edu.fgcu.cen4072;

import java.util.Comparator;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InventoryTests extends BrowserTest {
    @Test(description = "06 Product cards show core item information")
    public void displaysCompleteCards() {
        app.login();
        Assert.assertTrue(app.hasCompleteProductCards(), "Expected named, priced, addable items");
    }

    @Test(description = "07 Sort names A to Z")
    public void sortsNamesAscending() {
        app.login();
        app.sort("az");
        assertOrdered(app.inventoryNames(), Comparator.naturalOrder());
    }

    @Test(description = "08 Sort names Z to A")
    public void sortsNamesDescending() {
        app.login();
        app.sort("za");
        assertOrdered(app.inventoryNames(), Comparator.reverseOrder());
    }

    @Test(description = "09 Sort prices low to high")
    public void sortsPricesAscending() {
        app.login();
        app.sort("lohi");
        assertOrdered(app.inventoryPrices(), Comparator.naturalOrder());
    }

    @Test(description = "10 Sort prices high to low")
    public void sortsPricesDescending() {
        app.login();
        app.sort("hilo");
        assertOrdered(app.inventoryPrices(), Comparator.reverseOrder());
    }

    private static <T> void assertOrdered(List<T> values, Comparator<T> order) {
        Assert.assertTrue(values.size() > 1, "Sorting requires at least two items");
        Assert.assertEquals(values, values.stream().sorted(order).toList(), "Unexpected sort order");
    }
}
