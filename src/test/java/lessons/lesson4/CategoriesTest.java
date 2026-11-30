package lessons.lesson4;

import org.base.config.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.*;

public class CategoriesTest extends BaseTest {
    @Test
    public void categoriesTest(){
        List<String> expectedCategoriesList = List.of("Phones", "Laptops", "Monitors");

        List<String> actualCategoriesList = $$(byXpath("//div[@class='list-group']/a[position()>1]")).texts();

        Assert.assertEquals(actualCategoriesList, expectedCategoriesList);
    }
}
