package lessons.lesson4;

import org.base.config.BaseTest;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.$;

public class AssertionsTest extends BaseTest {
    @Test
    public void assertionTest(){
        $(byXpath("//input[@placeholder='Username']")).shouldBe(visible).append("asd");
    }
}
