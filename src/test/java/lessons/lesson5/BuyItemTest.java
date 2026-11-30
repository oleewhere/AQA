package lessons.lesson5;

import org.base.config.BaseTest;
import org.base.pages.Product;
import org.testng.Assert;
import org.testng.annotations.Test;

import static org.base.Pages.*;

public class BuyItemTest extends BaseTest {
    @Test
    public void buyItemTest() {
        Product itemFromHomePage = homePage().getItemFromHomePage();

        homePage().clickProduct();

        detailedItemPage().clickAddToCartButton();

        navigationPage().clickCartButton();

        Product itemFromCartPage = cartPage().getItemFromCartPage();

        Assert.assertEquals(itemFromHomePage,  itemFromCartPage);

        cartPage().clickPlaceOrderButton();

        cartPage().fillPlaceOrderForm();

        Assert.assertTrue(cartPage().isPurchaseSuccessful());
    }
}
