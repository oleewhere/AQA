package lessons.lesson5;

import org.base.config.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import static org.base.Pages.*;
import static org.base.helpers.Constants.*;

public class PatternsTest extends BaseTest {
    @Test
    public void patternsTest() {
        loginPage().typeUsername(LOGIN_USERNAME);
        loginPage().typePassword(LOGIN_PASSWORD);
        loginPage().clickLoginButton();

        mainPage().waitAppLogo();

        String headerTextFromMainPage = mainPage().getItems().get(0).text();

        mainPage().clickAddToCartButton();
        mainPage().clickShoppingCartButton();

        String headerTextFromYourCartPage = yourCartPage().getItems().get(0).text();

        Assert.assertEquals(headerTextFromMainPage, headerTextFromYourCartPage);

        yourCartPage().clickCheckoutButton();

        checkoutYourInformationPage().filInformationInputs(FIRSTNAME, LASTNAME, ZIP);
        checkoutYourInformationPage().clickContinueButton();

        String headerTextFromCheckoutOverviewPage = checkoutOverviewPage().getItems().get(0).text();

        Assert.assertEquals(headerTextFromMainPage, headerTextFromCheckoutOverviewPage);

        checkoutOverviewPage().clickFinishButton();

        Assert.assertTrue(checkoutCompletePage().isCompleteHeaderVisible(), "Complete header is not visible");
        checkoutCompletePage().clickBackHomeButton();
    }
}
