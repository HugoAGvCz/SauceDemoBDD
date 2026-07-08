package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utilities.CommonFlows;

public class LoginStepDefinitions {
    private final CommonFlows commonFlows = new CommonFlows();
    private final LoginPage loginPage = new LoginPage();

    @Given("el usuario navega a la pagina del login")
    public void goToLoginPage() {
        commonFlows.goToLoginPage();
    }

    @When("El usuario escribe las credenciales {string} con password {string}")
    public void invalidUserAndPassword(String username, String password) {
        loginPage.fillLogin(username, password);
    }

    @Then("Aparece el mensaje indica {string}")
    public void verifyErrorMessage(String message) {
        loginPage.verifyErrorMessage(message);
    }

    @Then("El usuario verifica que la UI tenga los elementos correctos")
    public void verifyLoginUI() {
        loginPage.verifyPage();
    }
}
