package com.co.choucair.stepdefinitions;

import com.co.choucair.models.SauceData;
import com.co.choucair.questions.ElMensajeDeConfirmacion;
import com.co.choucair.questions.ElMensajeDeErrorLogin;
import com.co.choucair.tasks.AgregarProductoAlCarrito;
import com.co.choucair.tasks.CompletarCompra;
import com.co.choucair.tasks.IniciarSesionSauce;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import java.util.Map;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class SauceDemoStepDefinitions {

    private static final String URL_SAUCEDEMO = "https://" + "saucedemo.com";

    @Before
    public void configurarEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("que el usuario abre la pagina de SauceDemo")
    public void queElUsuarioAbreLaPaginaDeSauceDemo() {
        OnStage.theActorCalled("Cliente").wasAbleTo(
                Open.url(URL_SAUCEDEMO)
        );
    }

    @When("inicia sesion y completa la compra del producto")
    public void iniciaSesionYCompletaLaCompraDelProducto(DataTable dataTable) {
        Map<String, String> fila = dataTable.asMaps(String.class, String.class).get(0);
        SauceData datos = new SauceData(fila);

        OnStage.theActorInTheSpotlight().attemptsTo(
                IniciarSesionSauce.conCredenciales(datos),
                AgregarProductoAlCarrito.yVerCarrito(),
                CompletarCompra.conDatosDeEnvio(datos)
        );
    }

    @Then("deberia ver el mensaje de confirmacion {string}")
    public void deberiaVerElMensajeDeConfirmacion(String mensajeEsperado) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(ElMensajeDeConfirmacion.deLaOrden(), equalTo(mensajeEsperado))
        );
    }

    @When("intenta iniciar sesion con credenciales restringidas")
    public void intentaIniciarSesionConCredencialesRestringidas(DataTable dataTable) {
        Map<String, String> fila = dataTable.asMaps(String.class, String.class).get(0);
        SauceData datos = new SauceData(fila);

        OnStage.theActorInTheSpotlight().attemptsTo(
                IniciarSesionSauce.conCredenciales(datos)
        );
    }

    @Then("deberia ver el mensaje de alerta {string}")
    public void deberiaVerElMensajeDeAlerta(String mensajeEsperado) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(ElMensajeDeErrorLogin.enPantalla(), equalTo(mensajeEsperado))
        );
    }
}