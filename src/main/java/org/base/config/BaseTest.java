package org.base.config;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.testng.annotations.*;
import com.codeborne.selenide.testng.TextReport;

@Listeners({TextReport.class})
public class BaseTest {
    @BeforeTest
    public void config(){
        Configuration.browser = "chrome";
        Configuration.browserSize = "1280x920";
        Configuration.holdBrowserOpen = false;
        Configuration.timeout = 10000;
        Configuration.headless = true;
        Configuration.savePageSource = false;
        Configuration.screenshots = true;

        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(false)
        );
    }

    @BeforeMethod
//    https://www.stats.govt.nz/large-datasets/csv-files-for-download/
//    https://www.ps.uci.edu/~franklin/doc/file_upload.html
//    https://www.checkcps.com/double-click/
//    https://faculty.washington.edu/chudler/java/boxes.html
//    https://www.demoblaze.com
//    https://saucedemo.com
    public void login(){
        Selenide.open("https://saucedemo.com");
    }

    /*@AfterMethod
    public void cleanWebDriver(){
        Selenide.clearBrowserCookies();
        Selenide.refresh();
        Selenide.open("about:blank");
    }*/

    @AfterTest
    public void tearDown(){
        Selenide.closeWebDriver();
    }
}
