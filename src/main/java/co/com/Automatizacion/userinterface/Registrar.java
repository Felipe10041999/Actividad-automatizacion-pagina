package co.com.Automatizacion.userinterface;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class Registrar extends PageObject {

    public static Target INPUT_PRODUCTO = Target.the("Nombre del producto")
            .located(By.id("name"));
    public static Target INPUT_PRECIO = Target.the("Precio del producto")
            .located(By.id("price"));
    public static Target INPUT_FECHA = Target.the("Fecha del producto")
            .located(By.id("dateStocked"));
    public static Target BTN_SUBMIT = Target.the("Boton de registrar")
            .located(By.cssSelector("[data-testid='submit-form']"));
    public static Target TABLA_REGISTROS = Target.the("Tabla de registros")
            .locatedBy("//td[@data-testid='name']");
}
