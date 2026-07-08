package pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import utilities.BasePage;

public class NavBarPage extends BasePage {
    private final By navbarTitle = By.xpath("//div[text()='Swag Labs']");
    private final By burgerMenu = By.id("react-burger-menu-btn");


    @Override
    public void waitPageToLaod() {}

    @Override
    public void verifyPage() {
        Assertions.assertAll(
                () -> Assertions.assertTrue(find(navbarTitle).isDisplayed()),
                () -> Assertions.assertTrue(find(burgerMenu).isDisplayed())
        );
    }

    public void openMenuBurger() {
        find(burgerMenu).click();
    }
}
