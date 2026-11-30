package com.co.choucair.questions;

import com.co.choucair.userinterfaces.SauceLoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ElMensajeDeErrorLogin implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        actor.attemptsTo(
                WaitUntil.the(SauceLoginPage.LBL_ERROR_MESSAGE, isVisible()).forNoMoreThan(10).seconds()
        );
        return Text.of(SauceLoginPage.LBL_ERROR_MESSAGE).answeredBy(actor);
    }

    public static ElMensajeDeErrorLogin enPantalla() {
        return new ElMensajeDeErrorLogin();
    }
}