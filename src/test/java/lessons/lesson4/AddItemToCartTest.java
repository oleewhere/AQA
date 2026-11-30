package lessons.lesson4;

import com.codeborne.selenide.Selenide;
import org.base.config.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.confirm;

public class AddItemToCartTest extends BaseTest {
    @Test
    public void addItemToCartTest(){
        $(byXpath("//a[text()='Iphone 6 32gb']")).shouldBe(clickable).click();
        $(byXpath("//a[@class='btn btn-success btn-lg']")).shouldBe(clickable).click();
        Selenide.sleep(1000);
        confirm();

        $(byXpath("//a[@id='cartur']")).shouldBe(clickable).click();
        Selenide.sleep(2000);
        Assert.assertTrue($(byXpath("//tr[@class='success']/td[text()='Iphone 6 32gb']")).is(visible));

        Selenide.sleep(5000);
        $(byXpath("//a[text()='Delete']")).shouldBe(clickable).click();
        Selenide.sleep(3000);
        Assert.assertFalse($(byXpath("//tr[@class='success']/td[text()='Iphone 6 32gb']")).is(visible));
    }
}
