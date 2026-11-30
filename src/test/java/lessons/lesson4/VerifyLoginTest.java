package lessons.lesson4;

import com.codeborne.selenide.Selenide;
import org.base.config.BaseTest;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.$;

public class VerifyLoginTest extends BaseTest {
    @Test
    public void signUpTest(){
        $(byXpath("//a[@id='signin2']")).shouldBe(clickable).click();
        $(byXpath("//input[@id='sign-username']")).shouldBe(and("input condition",empty, visible)).append("MineTestHelloWorldWTFISTS1833");
        $(byXpath("//input[@id='sign-password']")).shouldBe(and("input condition",empty, visible)).append("Test123");
        Selenide.sleep(500);
        $(byXpath("//button[text()='Sign up']")).shouldBe(clickable).click();
        Selenide.actions().sendKeys(Keys.ESCAPE).perform();

        $(byXpath("//div[@class='navbar-collapse']//li[5]")).shouldBe(clickable).click();
        $(byXpath("//input[@id='loginusername']")).shouldBe(and("input condition",empty, visible)).append("MineTestHelloWorldWTFISTS1833");
        $(byXpath("//input[@id='loginpassword']")).shouldBe(and("input condition",empty, visible)).append("Test123");
        Selenide.sleep(500);
        $(byXpath("(//button[@class='btn btn-secondary'])[3]")).shouldBe(clickable).click();

        $(byXpath("//a[text()='Welcome MineTestHelloWorldWTFISTS1833']")).shouldBe(visible, Duration.ofSeconds(15));
        Assert.assertTrue($(byXpath("//a[text()='Welcome MineTestHelloWorldWTFISTS1833']")).is(visible));
    }
}
