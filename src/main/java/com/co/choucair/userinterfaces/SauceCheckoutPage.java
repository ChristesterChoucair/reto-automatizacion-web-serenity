package com.co.choucair.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class SauceCheckoutPage {
    public static final Target BTN_CHECKOUT = Target.the("botón checkout")
            .located(By.id("checkout"));
    public static final Target TXT_FIRST_NAME = Target.the("campo nombre")
            .located(By.id("first-name"));
    public static final Target TXT_LAST_NAME = Target.the("campo apellido")
            .located(By.id("last-name"));
    public static final Target TXT_POSTAL_CODE = Target.the("campo código postal")
            .located(By.id("postal-code"));
    public static final Target BTN_CONTINUE = Target.the("botón continuar")
            .located(By.id("continue"));
    public static final Target BTN_FINISH = Target.the("botón finalizar compra")
            .located(By.id("finish"));
    public static final Target LBL_ORDER_COMPLETE = Target.the("mensaje de orden confirmada")
            .located(By.className("complete-header"));
}