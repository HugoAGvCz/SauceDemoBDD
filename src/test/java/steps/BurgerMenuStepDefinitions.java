package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.BurgerMenuPage;
import pages.LoginPage;
import utilities.CommonFlows;

public class BurgerMenuStepDefinitions {
    private final CommonFlows commonFlows = new CommonFlows();
    private final BurgerMenuPage burgerMenuPage = new BurgerMenuPage();
    private final LoginPage loginPage = new LoginPage();

    @Given("El usuario inicia sesión y da click en el burger menu")
    public void openBurgerMenu() {
        commonFlows.openBurgerMenu();
    }

    @When("el usuario da click en el botón de cerrar sesión")
    public void logOutButton() {
         burgerMenuPage.clickLogout();
    }

    @Then("se visualiza la UI de login")
    public void verifyLogOutButton() {
        loginPage.waitPageToLaod();
        loginPage.verifyPage();
    }


    @Then("El usuario verifica que la opción About tenga el link correcto {string}")
    public void verifyAboutLink(String aboutLink) {
        burgerMenuPage.verifyAboutLink(aboutLink);
    }
}
