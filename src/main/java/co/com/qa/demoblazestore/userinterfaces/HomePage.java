package co.com.qa.demoblazestore.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;


public class HomePage {

    public static final Target PRODUCT =
            Target.the("product {0}")
                    .locatedBy("//a[text()='{0}']");

    public static final Target CART =
            Target.the("cart link")
                    .located(By.id("cartur"));
}
