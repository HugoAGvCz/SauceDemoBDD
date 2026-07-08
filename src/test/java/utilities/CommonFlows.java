package utilities;

import data.DataGiver;
import models.Credencial;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import pages.*;

public class CommonFlows {
    private WebDriver getDriver() {
        return new WebDriverProvider().get();
    }

    private void assignLoginCookie() {
        getDriver().get("https://www.saucedemo.com/404");
        final Credencial validCredentials = DataGiver.getValidCredentials();
        final Cookie loginCookie =
                new Cookie("session-username", validCredentials.getUsername());
        getDriver().manage().addCookie(loginCookie);

    }

    public void goToLoginPage() {
        String url = "https://www.saucedemo.com";
        getDriver().get(url);

        new LoginPage().waitPageToLaod();
    }

    public void goToShoppingPage() {
        assignLoginCookie();
        getDriver().get("https://www.saucedemo.com/inventory.html");
        new ShoppingPage().waitPageToLaod();
    }

    public void openBurgerMenu() {
        goToShoppingPage();

        new NavBarPage().openMenuBurger();
        new BurgerMenuPage().waitPageToLaod();
    }

    public void goToItemDetails(String itemName) {
        goToShoppingPage();
        new ShoppingPage().goToItemDetail(itemName);
        new ItemDetailPage().waitPageToLaod();
    }
}
