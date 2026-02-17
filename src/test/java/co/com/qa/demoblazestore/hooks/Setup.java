package co.com.qa.demoblazestore.hooks;


import co.com.qa.demoblazestore.utils.WebDriverFactory;
import io.cucumber.java.Before;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

public class Setup {

    public static Actor fabian;

    @Before
    public void setTheStage() {

        OnStage.setTheStage(new OnlineCast());

        fabian = Actor.named("Fabian");

        fabian.can(
                BrowseTheWeb.with(WebDriverFactory.driver())
        );
    }
}
