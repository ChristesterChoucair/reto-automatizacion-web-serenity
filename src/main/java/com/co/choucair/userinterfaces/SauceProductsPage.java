package com.co.choucair.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class SauceProductsPage {
    public static final Target BTN_ADD_BACKPACK = Target.the("botón agregar mochila al carrito")
            .located(By.id("add-to-cart-sauce-labs-backpack"));
    public static final Target LNK_SHOPPING_CART = Target.the("ícono del carrito de compras")
            .located(By.className("shopping_cart_link"));
}