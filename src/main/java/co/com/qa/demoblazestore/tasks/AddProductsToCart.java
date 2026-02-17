package co.com.qa.demoblazestore.tasks;

import co.com.qa.demoblazestore.interactions.AcceptBrowserAlert;
import co.com.qa.demoblazestore.userinterfaces.HomePage;
import co.com.qa.demoblazestore.userinterfaces.ProductPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;

import java.util.List;

public class AddProductsToCart implements Task {

    private final List<String> products;

    public AddProductsToCart(List<String> products){
        this.products = products;
    }

    public static AddProductsToCart called(List<String> products){
        return Tasks.instrumented(AddProductsToCart.class, products);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        for(String product : products){

            actor.attemptsTo(
                    Click.on(HomePage.PRODUCT.of(product)),
                    Click.on(ProductPage.ADD_TO_CART),
                    AcceptBrowserAlert.now(),
                    Open.url("https://www.demoblaze.com")
            );
        }

        actor.attemptsTo(Click.on(HomePage.CART));
    }
}
