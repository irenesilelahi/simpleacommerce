package android.tests.profile;

import android.base.BaseTest;
import android.pages.Profile;
import org.testng.Assert;
import org.testng.annotations.Test;

public class negativeLoginTest_invalidEmail extends BaseTest {

    @Test
    public void loginWithInvalidEmail() {
        Profile profile = new Profile(driver);

        profile.openLoginPage();
        profile.enterEmail("invalid email");
        profile.enterPassword("P@ssw0rd");
        profile.clickLogin();

        Assert.assertTrue(profile.isErrorMessageDisplayed());
    }

}