package lessons.lesson3;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import org.apache.commons.io.FileUtils;
import org.base.config.BaseTest;
import org.openqa.selenium.Keys;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.util.List;

import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class WorkWithElementsTest extends BaseTest {
//    @Test
//    public void downloadTest() throws IOException {
//        File download = $(byXpath("(//h3/a)[1]")).scrollTo().download();
//        String path =  download.getPath();
//        System.out.println(path);
//        FileUtils.deleteDirectory(new File("build/downloads"));
//    }
//    @Test
//    public void hoverTest(){
//        $(byXpath("//nav[@class='nav-menu']//div[@class='nav-link-cluster']")).hover();
//    }
//
//    public static String getFilePathByName(String fileName){
//        return new File("src/main/resources/files" + fileName).getAbsolutePath();
//    }
//
//    @Test
//    public void uploadFile() {
//        $(byXpath("//input[@type='file']")).uploadFile(new File(getFilePathByName("annual-enterprise-survey-2025-financial-year-provisional-size-bands.csv")));
//    }
//
//    @Test
//    public void workWithElementsTest()
//    {
//        $(byXpath("//input[@id='user-name']")).append("standard_user");
//        $(byCssSelector("[placeholder='Password']")).append("secret_sauce");
//        Selenide.actions().sendKeys(Keys.ENTER).perform();
//        $(byId("password")).append("asdasd");
//        $(byClassName("input_error")).append("asd");
//        $(byName("user-name")).append("test");
//        $(byTagName("input")).append("asd");
//        $(byAttribute("placeholder", "Username")).append("test");
//        $(by("placeholder", "Password")).append("test");
//        $(byValue("test")).append("asd");
//        String text = $(byXpath("//div[@class='login_logo']")).text();
//        $(byCssSelector("#login-button")).submit();
//        $(byCssSelector("#login-button")).click();
//        $(byCssSelector(".input_error")).append("test");
//        $(byCssSelector("#password.input_error.form_input")).append("test");
//        $(byCssSelector("input")).append("test");
//        $(byCssSelector("input[placeholder='Password'][data-test='password']")).append("asdasd");
//        $(byCssSelector("input.submit-button")).submit();
//        $(byXpath("//input[@id='user-name']")).clear();
//        String value = $(byXpath("//input[@id='user-name']")).getValue();
//        for (int i = 0; i < value.length(); i++) {
//            Selenide.actions().sendKeys($(byXpath("//input[@id='user-name']")), Keys.BACK_SPACE).perform();
//        }
//        $(byCssSelector(".product_sort_container")).selectOption(1);
//        Selenide.sleep(2000);
//        Selenide.actions().sendKeys(Keys.ESCAPE).perform();
//        ElementsCollection elementsCollection = $$(byXpath("//div[@class='inventory_item_name ']"));
//        String text = elementsCollection.get(3).getText();
//        System.out.println(text);
//
//        ElementsCollection buttonsCollection = $$(byXpath("//button[text()='Add to cart']"));
//
//        while (buttonsCollection.size() > 0) {
//            $(byXpath("//button[text()='Add to cart']")).click();
//        }
//        $(byXpath("//a[text()='X']")).click();
//        Selenide.switchTo().window(1);
//        Selenide.sleep(3000);
//        $(byXpath("//div[@class='flex flex-col gap-0.5']//button[@class='max-w-full text-[length:inherit] font-normal text-brand hover:underline']")).click();
//        Selenide.closeWindow();
//        Selenide.switchTo().window(0);
//        ElementsCollection elementsCollection = $$(byXpath("//div[@class='inventory_item_name ']"));
//        System.out.println(elementsCollection);
//    }
//    @Test
//    public void doubleClickTest(){
//        $(byXpath("//div[@class='text-center px-4']")).doubleClick();
//    }

    @Test
    public void loginTest(){
        //Login
        $(byXpath("//div[@class='navbar-collapse']//li[5]")).click();
        $(byXpath("//input[@id='loginusername']")).append("usertest");
        $(byXpath("//input[@id='loginpassword']")).append("usertest123");
        Selenide.sleep(500);
        $(byXpath("(//button[@class='btn btn-secondary'])[3]")).click();

        //Signup
        $(byXpath("//a[@id='signin2']")).click();
        $(byXpath("//input[@id='sign-username']")).append("usertest");
        $(byXpath("//input[@id='sign-password']")).append("usertest123");
        Selenide.sleep(500);
        $(byXpath("(//button[@class='btn btn-secondary'])[2]")).click();

        //Categories
        ElementsCollection categoriesCollection = $$(byXpath("//a[@class='list-group-item'][position()>1]"));

        for (int i = 0; i < categoriesCollection.size(); i++) {
            categoriesCollection.get(i).click();
        }

        //Navbar
        $(byXpath("//li[@class='nav-item active']")).click();
        Selenide.sleep(1000);

        $(byXpath("//li[@class='nav-item']")).click();
        Selenide.sleep(500);
        $(byXpath("//button[@class='btn btn-secondary']")).click();
        Selenide.sleep(1000);

        $(byXpath("//li[@class='nav-item'][2]")).click();
        Selenide.sleep(500);
        $(byXpath("(//button[@class='btn btn-secondary'])[4]")).click();
        Selenide.sleep(1000);

        $(byXpath("//li[@class='nav-item'][3]")).click();
        Selenide.sleep(500);
        $(byXpath("//a[@id='nava']")).click();
        Selenide.sleep(1000);

        //PhonesCollection
        ElementsCollection phonesElements = $$(byXpath("//h4[@class='card-title']"));
        List<String> phonesElementsTexts = $$(byXpath("//h4[@class='card-title']")).texts();
        int iphoneIndex = phonesElementsTexts.indexOf("Iphone 6 32gb");
        phonesElements.get(iphoneIndex).click();
        $(byXpath("//a[text()='Add to cart']")).click();
    }
}
