package co.com.Automatizacion.stepsdefinitions;
import co.com.Automatizacion.models.DatosRegistro;
import co.com.Automatizacion.questions.ValidacionRegistro;
import co.com.Automatizacion.tasks.Registrar;
import cucumber.api.java.es.Dado;
import cucumber.api.java.es.Cuando;
import cucumber.api.java.es.Entonces;
import co.com.Automatizacion.tasks.AbrirPagina;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import cucumber.api.DataTable;
import java.util.List;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class AutomatizacionStepDefinition {
    @Dado("^que el usuario se encuentre en la pagina de pruebas en el modulo de productos$")
    public void queElUsuarioSeEncuentreEnLaPaginaDePruebasEnElModuloDeProductos() {
        theActorInTheSpotlight().wasAbleTo(AbrirPagina.pagina());
    }

    @Cuando("^ingresa los datos necesario para el registro del producto:$")
    public void ingresaLosDatosNecesarioParaElRegistroDelProducto(List<DatosRegistro>datos) {
        theActorInTheSpotlight().attemptsTo(Registrar.registrar(datos));
    }

    @Entonces("^Se debe verificar que el producto esté registrado en la tabla de productos$")
    public void seDebeVerificarQueElProductoEstéRegistradoEnLaTablaDeProductos() {
        theActorInTheSpotlight().should(seeThat(ValidacionRegistro.validacionRegistro()));
    }
}
