package co.com.qa.demoblazestore.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CheckoutForm {

    public static final Target NAME = Target.the("name").located(By.id("name"));
    public static final Target COUNTRY = Target.the("country").located(By.id("country"));
    public static final Target CITY = Target.the("city").located(By.id("city"));
    public static final Target CARD = Target.the("card").located(By.id("card"));
    public static final Target MONTH = Target.the("month").located(By.id("month"));
    public static final Target YEAR = Target.the("year").located(By.id("year"));

    public static final Target PURCHASE =
            Target.the("purchase button")
                    .located(By.xpath("//button[text()='Purchase']"));

    public static final Target SUCCESS_MESSAGE =
            Target.the("success alert")
                    .located(By.className("sweet-alert"));
}
