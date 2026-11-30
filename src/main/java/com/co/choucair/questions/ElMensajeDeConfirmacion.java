package com.co.choucair.questions;

import com.co.choucair.userinterfaces.SauceCheckoutPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ElMensajeDeConfirmacion implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        actor.attemptsTo(
                WaitUntil.the(SauceCheckoutPage.LBL_ORDER_COMPLETE, isVisible()).forNoMoreThan(10).seconds()
        );
        return Text.of(SauceCheckoutPage.LBL_ORDER_COMPLETE).answeredBy(actor);
    }

    public static ElMensajeDeConfirmacion deLaOrden() {
        return new ElMensajeDeConfirmacion();
    }
}
