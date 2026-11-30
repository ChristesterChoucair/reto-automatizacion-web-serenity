package com.co.choucair.tasks;

import com.co.choucair.models.SauceData;
import com.co.choucair.userinterfaces.SauceLoginPage;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class IniciarSesionSauce implements Task {

    private final SauceData datos;

    public IniciarSesionSauce(SauceData datos) {
        this.datos = datos;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(SauceLoginPage.TXT_USERNAME, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(datos.getUsuario()).into(SauceLoginPage.TXT_USERNAME),
                Enter.theValue(datos.getClave()).into(SauceLoginPage.TXT_PASSWORD),
                Click.on(SauceLoginPage.BTN_LOGIN)
        );
    }

    public static IniciarSesionSauce conCredenciales(SauceData datos) {
        return Instrumented.instanceOf(IniciarSesionSauce.class).withProperties(datos);
    }
}