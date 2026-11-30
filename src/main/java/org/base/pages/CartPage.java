package org.base.pages;

import com.codeborne.selenide.Selenide;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.$;

public class CartPage {
    private String title = "//tr[@class='success']/td[text()='Samsung galaxy s6']";
    private String price = "//tr[@class='success']/td[text()='360']";
    private String placeOrder = "//button[text()='Place Order']";
    private String name = "//input[@id='name']";
    private String country = "//input[@id='country']";
    private String city = "//input[@id='city']";
    private String card = "//input[@id='card']";
    private String month = "//input[@id='month']";
    private String year = "//input[@id='year']";
    private String purchase = "//button[text()='Purchase']";
    private String successfulPurchase = "//h2[text()='Thank you for your purchase!']";

    public Product getItemFromCartPage(){
        Product product = new Product();
        product.setName($(byXpath(title)).shouldBe(visible, Duration.ofSeconds(10)).text());
        product.setPrice(Integer.parseInt($(byXpath(price)).shouldBe(visible).text()));
        return product;
    }
    public void clickPlaceOrderButton(){
        $(byXpath(placeOrder)).shouldBe(clickable).click();
    }

    public void fillPlaceOrderForm(){
        $(byXpath(name)).shouldBe(visible).append("Test");
        $(byXpath(country)).shouldBe(visible).append("Ukraine");
        $(byXpath(city)).shouldBe(visible).append("Kyiv");
        $(byXpath(card)).shouldBe(visible).append("44411234432112314");
        $(byXpath(month)).shouldBe(visible).append("November");
        $(byXpath(year)).shouldBe(visible).append("2027");
        $(byXpath(purchase)).shouldBe(clickable).click();
    }

    public boolean isPurchaseSuccessful(){
        Selenide.sleep(2000);
        return $(byXpath(purchase)).is(visible);
    }
}
