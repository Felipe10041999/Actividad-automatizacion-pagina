package co.com.Automatizacion.tasks;

import co.com.Automatizacion.models.DatosRegistro;
import co.com.Automatizacion.utils.hooks.RegistroVariable;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import org.apache.commons.lang3.RandomStringUtils;
import net.serenitybdd.screenplay.Actor;


import java.util.List;
import static co.com.Automatizacion.userinterface.Registrar.*;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class Registrar implements Task {

    private List<DatosRegistro>datos;

    public Registrar (List<DatosRegistro>datos){this.datos=datos;};
    public static Registrar registrar(List<DatosRegistro>datos){
        return Instrumented.instanceOf(Registrar.class).withProperties(datos);
    }

    String Numero= RandomStringUtils.random(2,false,true);

    @Override
    public <T extends Actor>void performAs(T actor){
        actor.attemptsTo(
                Click.on(INPUT_PRODUCTO),
                Enter.theValue(datos.get(0).getName()).into(INPUT_PRODUCTO),
                Click.on(INPUT_PRECIO),
                Enter.theValue(String.valueOf(datos.get(0).getPrice())).into(INPUT_PRECIO),
                Click.on(INPUT_FECHA),
                Enter.theValue(datos.get(0).getDate_stocked()).into(INPUT_FECHA),
                Click.on(BTN_SUBMIT)
        );
        theActorInTheSpotlight().remember(RegistroVariable.registro.toString(),datos.get(0).getName());
    }

}
