package co.com.Automatizacion.questions;

import co.com.Automatizacion.utils.hooks.RegistroVariable;
import net.serenitybdd.screenplay.Question;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.questions.Text;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import java.util.List;
import static co.com.Automatizacion.userinterface.Registrar.TABLA_REGISTROS;

public class ValidacionRegistro implements Question<Boolean> {

    private static final Logger logger = LoggerFactory.getLogger(ValidacionRegistro.class);
    public static  ValidacionRegistro validacionRegistro(){return new ValidacionRegistro();}

    @Override
    public Boolean answeredBy(Actor actor){
        try{
            String texto = theActorInTheSpotlight().recall(RegistroVariable.registro.toString());
            logger.info("Validando que el producto esta en la tabla"+texto);
            List<String> nombres = Text.of(TABLA_REGISTROS).viewedBy(actor).asList();

            for (String nombre: nombres){
                if (nombre.equalsIgnoreCase(texto.trim())){
                    logger.info("EL producto fue encontrado", texto);
                    return true;
                }
            }
            logger.warn("El producto no fue encontrado", texto);
            return false;

        }catch(Exception e){
            logger.error("Error al realizar el registro:" + e.getMessage());
            return false;
        }

    }
}
