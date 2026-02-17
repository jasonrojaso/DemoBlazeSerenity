package co.com.qa.demoblazestore.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CartPage {

    public static final Target PLACE_ORDER =
            Target.the("place order")
                    .located(By.xpath("//button[text()='Place Order']"));
}
