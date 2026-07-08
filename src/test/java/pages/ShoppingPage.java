package pages;

import models.ItemProduct;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.locators.RelativeLocator;
import utilities.BasePage;

import java.util.List;

public class ShoppingPage extends BasePage {
    private final By inventoryList = By.cssSelector("div[class='inventory_list']");
    private final By productsTitle = By.xpath("//span[text()='Products']");
    private final By selectItem = By.className("product_sort_container");

    private By getProductsPrice(String itemName) {
        return RelativeLocator
                .with(By.className("inventory_item_price"))
                .below(getItemName(itemName));
    }

    private By getItemName(String itemName) {
        String xpath = String.format("//div[text()='%s']", itemName);
        return By.xpath(xpath);
    }

    @Override
    public void waitPageToLaod() {
        waitPage(inventoryList, this.getClass().getSimpleName());
    }

    @Override
    public void verifyPage() {
        Assertions.assertAll(
                () -> Assertions.assertTrue(find(inventoryList).isDisplayed()),
                () -> Assertions.assertTrue(find(productsTitle).isDisplayed()),
                () -> Assertions.assertTrue(find(selectItem).isDisplayed())
        );
    }

    public void goToItemDetail(String itemName) {
        find(getItemName(itemName)).click();
    }

    public void verifyProductsPrice(List<ItemProduct> itemProductList) {

        Assertions.assertAll(
                itemProductList.stream().map(itemProduct -> () ->{
                    final WebElement priceLabel = find(getProductsPrice(itemProduct.getNombre()));
                    final double price = Double.parseDouble(
                            priceLabel.getText().replace("$","")
                    );
                    final double expectedPrice = Double.parseDouble(itemProduct.getPrecio());
                    Assertions.assertEquals(
                            price, expectedPrice,
                            String.format("Falló: %s", itemProduct.getNombre())
                    );
                })
        );

//        for (ItemProduct itemProduct : itemProductList) {
//            final WebElement priceLabel = find(getProductsPrice(itemProduct.getNombre()));
//            final double price = Double.parseDouble(
//                    priceLabel.getText().replace("$","")
//            );
//
//            final double expectedPrice = Double.parseDouble(itemProduct.getPrecio());
//            softAssert.assertEquals(price, expectedPrice,
//                    String.format("Falló: %s", itemProduct.getNombre()));
//        }
//        softAssert.assertAll();
    }
}
