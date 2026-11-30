package com.co.choucair.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class SauceLoginPage {
    public static final Target TXT_USERNAME = Target.the("campo de usuario")
            .located(By.id("user-name"));
    public static final Target TXT_PASSWORD = Target.the("campo de contraseña")
            .located(By.id("password"));
    public static final Target BTN_LOGIN = Target.the("botón de iniciar sesión")
            .located(By.id("login-button"));
    public static final Target LBL_ERROR_MESSAGE = Target.the("mensaje de error de login")
            .located(By.cssSelector("h3[data-test='error']"));
}