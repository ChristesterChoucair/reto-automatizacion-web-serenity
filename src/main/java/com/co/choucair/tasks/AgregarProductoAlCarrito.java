package com.co.choucair.tasks;

import com.co.choucair.userinterfaces.SauceProductsPage;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AgregarProductoAlCarrito implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(SauceProductsPage.BTN_ADD_BACKPACK, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(SauceProductsPage.BTN_ADD_BACKPACK),
                Click.on(SauceProductsPage.LNK_SHOPPING_CART)
        );
    }

    public static AgregarProductoAlCarrito yVerCarrito() {
        return Instrumented.instanceOf(AgregarProductoAlCarrito.class).withProperties();
    }
}