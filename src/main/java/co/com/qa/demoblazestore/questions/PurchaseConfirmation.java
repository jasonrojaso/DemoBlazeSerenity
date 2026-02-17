package co.com.qa.demoblazestore.questions;

import co.com.qa.demoblazestore.userinterfaces.CheckoutForm;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class PurchaseConfirmation implements Question<Boolean> {

    public static PurchaseConfirmation isVisible(){
        return new PurchaseConfirmation();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return CheckoutForm.SUCCESS_MESSAGE
                .resolveFor(actor)
                .isVisible();
    }
}
