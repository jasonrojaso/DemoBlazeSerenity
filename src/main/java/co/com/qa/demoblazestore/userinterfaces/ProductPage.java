package co.com.qa.demoblazestore.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ProductPage {

    public static final Target ADD_TO_CART =
            Target.the("add product button")
                    .located(By.linkText("Add to cart"));
}
