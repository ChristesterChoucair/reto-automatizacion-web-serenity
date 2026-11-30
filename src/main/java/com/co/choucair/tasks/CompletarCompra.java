package com.co.choucair.tasks;

import com.co.choucair.models.SauceData;
import com.co.choucair.userinterfaces.SauceCheckoutPage;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CompletarCompra implements Task {

    private final SauceData datos;

    public CompletarCompra(SauceData datos) {
        this.datos = datos;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(SauceCheckoutPage.BTN_CHECKOUT, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(SauceCheckoutPage.BTN_CHECKOUT),
                WaitUntil.the(SauceCheckoutPage.TXT_FIRST_NAME, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(datos.getNombre()).into(SauceCheckoutPage.TXT_FIRST_NAME),
                Enter.theValue(datos.getApellido()).into(SauceCheckoutPage.TXT_LAST_NAME),
                Enter.theValue(datos.getCodigoPostal()).into(SauceCheckoutPage.TXT_POSTAL_CODE),
                Click.on(SauceCheckoutPage.BTN_CONTINUE),
                WaitUntil.the(SauceCheckoutPage.BTN_FINISH, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(SauceCheckoutPage.BTN_FINISH)
        );
    }

    public static CompletarCompra conDatosDeEnvio(SauceData datos) {
        return Instrumented.instanceOf(CompletarCompra.class).withProperties(datos);
    }
}