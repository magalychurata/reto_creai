package Functions;

import java.time.LocalDateTime;

public class funcionExcepciones {

    public void logError(String detalleError,Exception Error){
        System.out.println(LocalDateTime.now().toString()+" - "+ detalleError + " - "+ Error.getMessage());

    }
}
