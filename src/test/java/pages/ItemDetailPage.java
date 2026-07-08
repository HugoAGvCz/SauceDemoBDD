package pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import utilities.BasePage;

public class ItemDetailPage extends BasePage {
    private final By itemName = By.xpath("//div[@data-test='inventory-item-name']");
    private final By itemImage = By.xpath("//div//img[@class='inventory_details_img']");
    private final By itemDesc = By.xpath("//div[@data-test='inventory-item-desc']");
    private final By itemPrice = By.xpath("//div[@data-test='inventory-item-price']");
    private final By addToCartButton = By.xpath("//div//button[@data-test='add-to-cart']");
    private final By backButton = By.xpath("//button[@data-test='back-to-products']");

    @Override
    public void waitPageToLaod() {
        waitPage(itemName, this.getClass().getSimpleName());
    }

    @Override
    public void verifyPage() {
        Assertions.assertAll(
                () -> Assertions.assertTrue(find(itemName).isDisplayed()),
                () -> Assertions.assertTrue(find(itemImage).isDisplayed()),
                () -> Assertions.assertTrue(find(itemDesc).isDisplayed()),
                () -> Assertions.assertTrue(find(itemPrice).isDisplayed()),
                () -> Assertions.assertTrue(find(addToCartButton).isDisplayed()),
                () -> Assertions.assertTrue(find(backButton).isDisplayed())
        );
    }

    public void clickBackToProducts() {
        find(backButton).click();
    }
}
