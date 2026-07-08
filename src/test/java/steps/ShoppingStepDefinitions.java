package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.ShoppingPage;
import utilities.CommonFlows;

public class ShoppingStepDefinitions {
    private CommonFlows commonFlows = new CommonFlows();
    private ShoppingPage shoppingPage = new ShoppingPage();

    @Given("El usuario inicia sesión en la página de shopping")
    public void shoppingPageLogin() {
        commonFlows.goToShoppingPage();
    }

    @Then("El usuario verifica que la UI de Shopping tenga los elementos correctos")
    public void verifyShoppingPageUI() {
        shoppingPage.verifyPage();
    }
}
