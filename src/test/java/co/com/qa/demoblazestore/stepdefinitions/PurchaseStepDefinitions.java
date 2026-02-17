package co.com.qa.demoblazestore.stepdefinitions;

import co.com.qa.demoblazestore.models.PurchaseData;
import co.com.qa.demoblazestore.questions.PurchaseConfirmation;
import co.com.qa.demoblazestore.tasks.AddProductsToCart;
import co.com.qa.demoblazestore.tasks.PerformCheckout;
import co.com.qa.demoblazestore.utils.WebDriverFactory;
import io.cucumber.java.Before;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import co.com.qa.demoblazestore.tasks.OpenStore;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;



import java.util.List;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;


public class PurchaseStepDefinitions {

    Actor fabian;

    @Before
    public void setUp(){
        fabian = Actor.named("Fabian");
        fabian.can(BrowseTheWeb.with(WebDriverFactory.driver()));
    }

    @Given("Fabian navigates to the store")
    public void openStore() {
        fabian.wasAbleTo(OpenStore.page());
    }

    @When("he adds products to the cart")
    public void addProducts() {

        fabian.attemptsTo(
                AddProductsToCart.called(
                        List.of("Samsung galaxy s6","Nokia lumia 1520")
                )
        );
    }

    @When("he performs the checkout")
    public void checkout() {

        PurchaseData data = new PurchaseData();
        data.name="Fabian";
        data.country="Colombia";
        data.city="Medellin";
        data.card="123456";
        data.month="02";
        data.year="2026";

        fabian.attemptsTo(PerformCheckout.with(data));
    }

    @Then("he should see a successful purchase message")
    public void validatePurchase() {
        fabian.should(seeThat(PurchaseConfirmation.isVisible()));
    }
}
