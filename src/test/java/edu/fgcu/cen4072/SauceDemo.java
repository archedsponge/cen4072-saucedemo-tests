package edu.fgcu.cen4072;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

/** The selectors and page actions are here; test classes own the assertions. */
final class SauceDemo {
    static final String BACKPACK = "Sauce Labs Backpack";
    static final String BIKE_LIGHT = "Sauce Labs Bike Light";
    static final String BOLT_SHIRT = "Sauce Labs Bolt T-Shirt";
    static final String STANDARD_USER = "standard_user";
    // Public sample credentials displayed by SauceDemo. Never use a personal password.
    static final String DEMO_PASSWORD = "secret_sauce";

    record Item(String name, String description, BigDecimal price) {}

    private final WebDriver driver;
    private final WebDriverWait wait;

    SauceDemo(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(8));
    }

    static By data(String value) {
        return By.cssSelector("[data-test='" + value + "']");
    }

    private WebElement shown(String name) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(data(name)));
    }

    private void click(String name) {
        wait.until(ExpectedConditions.elementToBeClickable(data(name))).click();
    }

    private void type(String name, String value) {
        WebElement field = shown(name);
        field.clear();
        field.sendKeys(value);
    }

    private String text(String name) {
        return shown(name).getText().strip();
    }

    static BigDecimal amount(String label) {
        int currency = label.lastIndexOf('$');
        if (currency < 0) {
            throw new IllegalArgumentException("Missing currency in: " + label);
        }
        return new BigDecimal(label.substring(currency + 1).strip().replace(",", ""));
    }

    String path() {
        return java.net.URI.create(driver.getCurrentUrl()).getPath();
    }

    String title() {
        return text("title");
    }

    String error() {
        return text("error");
    }

    void submitLogin(String username, String password) {
        type("username", username);
        type("password", password);
        click("login-button");
    }

    void login() {
        submitLogin(STANDARD_USER, DEMO_PASSWORD);
        shown("inventory-list");
    }

    private List<WebElement> productCards() {
        return shown("inventory-list").findElements(data("inventory-item"));
    }

    private WebElement itemNamed(List<WebElement> rows, String name) {
        return rows.stream()
                .filter(row -> childText(row, "inventory-item-name").equals(name))
                .findFirst()
                .orElseThrow(() -> new AssertionError("Item not found: " + name));
    }

    private String childText(WebElement row, String name) {
        return row.findElement(data(name)).getText().strip();
    }

    Item inventoryItem(String name) {
        WebElement e = itemNamed(productCards(), name);
        return new Item(childText(e, "inventory-item-name"),
                childText(e, "inventory-item-desc"), amount(childText(e, "inventory-item-price")));
    }

    List<String> inventoryNames() {
        return productCards().stream().map(e -> childText(e, "inventory-item-name")).toList();
    }

    List<BigDecimal> inventoryPrices() {
        return productCards().stream().map(e -> amount(childText(e, "inventory-item-price"))).toList();
    }

    boolean hasCompleteProductCards() {
        List<WebElement> cards = productCards();
        return !cards.isEmpty() && cards.stream().allMatch(e ->
                !childText(e, "inventory-item-name").isBlank()
                && amount(childText(e, "inventory-item-price")).signum() > 0
                && e.findElement(By.cssSelector("button[data-test^='add-to-cart-']")).isDisplayed());
    }

    void sort(String value) {
        new Select(shown("product-sort-container")).selectByValue(value);
    }

    void openDetails(String name) {
        itemNamed(productCards(), name).findElement(data("inventory-item-name")).click();
        shown("inventory-item-name");
    }

    Item details() {
        return new Item(text("inventory-item-name"), text("inventory-item-desc"),
                amount(text("inventory-item-price")));
    }

    void backToProducts() {
        click("back-to-products");
        shown("inventory-list");
    }

    void addFromInventory(String name) {
        itemNamed(productCards(), name).findElement(By.cssSelector("button[data-test^='add-to-cart-']")).click();
    }

    void addFromDetails() {
        click("add-to-cart");
    }

    String detailsRemoveLabel() {
        return text("remove");
    }

    int cartCount() {
        return driver.findElements(data("shopping-cart-badge")).stream()
                .filter(WebElement::isDisplayed)
                .mapToInt(e -> Integer.parseInt(e.getText().strip()))
                .findFirst().orElse(0);
    }

    boolean badgeVisible() {
        return driver.findElements(data("shopping-cart-badge")).stream().anyMatch(WebElement::isDisplayed);
    }

    void openCart() {
        click("shopping-cart-link");
        shown("cart-list");
    }

    private List<WebElement> lineItems() {
        return shown("cart-list").findElements(data("inventory-item"));
    }

    List<String> cartNames() {
        return lineItems().stream().map(e -> childText(e, "inventory-item-name")).toList();
    }

    List<BigDecimal> lineTotals() {
        return lineItems().stream().map(row -> amount(childText(row, "inventory-item-price"))
                .multiply(new BigDecimal(childText(row, "item-quantity")))).toList();
    }

    String quantity(String name) {
        return childText(itemNamed(lineItems(), name), "item-quantity");
    }

    void removeFromCart(String name) {
        itemNamed(lineItems(), name).findElement(By.cssSelector("button[data-test^='remove-']")).click();
    }

    void continueShopping() {
        click("continue-shopping");
        shown("inventory-list");
    }

    void startCheckout() {
        click("checkout");
        shown("firstName");
    }

    void submitInformation(String first, String last, String zip) {
        type("firstName", first);
        type("lastName", last);
        type("postalCode", zip);
        click("continue");
    }

    void submitValidInformation() {
        submitInformation("Alex", "Test", "33965");
        shown("subtotal-label");
    }

    void cancelInformation() {
        click("cancel");
        shown("cart-list");
    }

    BigDecimal subtotal() { return amount(text("subtotal-label")); }
    BigDecimal tax() { return amount(text("tax-label")); }
    BigDecimal total() { return amount(text("total-label")); }
    String payment() { return text("payment-info-value"); }
    String shipping() { return text("shipping-info-value"); }

    void finish() {
        click("finish");
        shown("complete-header");
    }

    String confirmation() { return text("complete-header"); }

    void backHome() {
        click("back-to-products");
        shown("inventory-list");
    }

    void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("react-burger-menu-btn"))).click();
        click("logout-sidebar-link");
        shown("login-button");
    }
}
