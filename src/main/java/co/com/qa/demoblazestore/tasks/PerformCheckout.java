package co.com.qa.demoblazestore.tasks;

import co.com.qa.demoblazestore.models.PurchaseData;
import co.com.qa.demoblazestore.userinterfaces.CartPage;
import co.com.qa.demoblazestore.userinterfaces.CheckoutForm;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

public class PerformCheckout implements Task {

    private final PurchaseData data;

    public PerformCheckout(PurchaseData data){
        this.data = data;
    }

    public static PerformCheckout with(PurchaseData data){
        return Tasks.instrumented(PerformCheckout.class, data);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(CartPage.PLACE_ORDER),

                Enter.theValue(data.name).into(CheckoutForm.NAME),
                Enter.theValue(data.country).into(CheckoutForm.COUNTRY),
                Enter.theValue(data.city).into(CheckoutForm.CITY),
                Enter.theValue(data.card).into(CheckoutForm.CARD),
                Enter.theValue(data.month).into(CheckoutForm.MONTH),
                Enter.theValue(data.year).into(CheckoutForm.YEAR),

                Click.on(CheckoutForm.PURCHASE)
        );
    }
}
