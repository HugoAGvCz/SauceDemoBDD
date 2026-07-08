package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ItemDetailPage;
import pages.ShoppingPage;
import utilities.CommonFlows;

public class ItemDetailsStepDefinitions {
    private CommonFlows commonFlows = new CommonFlows();
    private ItemDetailPage itemDetailPage = new ItemDetailPage();
    private ShoppingPage shoppingPage = new ShoppingPage();

    @Given("El usuario se va al detalle del producto {string}")
    public void goToItemDetails(String item) {
        commonFlows.goToItemDetails(item);
    }

    @Then("El usuario verifica que la UI del detalle de un producto sea correcta")
    public void verifyItemDetails() {
        itemDetailPage.verifyPage();
    }

    @When("El usuario da click en el botón back to products")
    public void verifyBackToProductsButton() {
        itemDetailPage.clickBackToProducts();
    }

    @Then("La aplicación redirige a la página de shopping")
    public void backToShoppingPage() {
        shoppingPage.waitPageToLaod();
        shoppingPage.verifyPage();
    }
}
