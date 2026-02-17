package co.com.qa.demoblazestore.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "co.com.qa.demoblazestore.stepdefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)

public class PurchaseRunner {
}
