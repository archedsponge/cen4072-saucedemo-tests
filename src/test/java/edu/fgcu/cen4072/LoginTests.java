package edu.fgcu.cen4072;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BrowserTest {
    @Test(description = "01 Valid demo login opens Products")
    public void validLoginOpensProducts() {
        app.login();
        Assert.assertEquals(app.title(), "Products");
        Assert.assertEquals(app.path(), "/inventory.html");
    }

    @Test(description = "02 Wrong password is rejected")
    public void rejectsWrongPassword() {
        app.submitLogin(SauceDemo.STANDARD_USER, "wrong-demo-password");
        Assert.assertTrue(app.error().contains("do not match"));
    }

    @Test(description = "03 Username is required")
    public void requiresUsername() {
        app.submitLogin("", SauceDemo.DEMO_PASSWORD);
        Assert.assertTrue(app.error().contains("Username is required"));
    }

    @Test(description = "04 Password is required")
    public void requiresPassword() {
        app.submitLogin(SauceDemo.STANDARD_USER, "");
        Assert.assertTrue(app.error().contains("Password is required"));
    }

    @Test(description = "05 Demo locked account is rejected")
    public void rejectsLockedAccount() {
        app.submitLogin("locked_out_user", SauceDemo.DEMO_PASSWORD);
        Assert.assertTrue(app.error().contains("locked out"));
    }
}
