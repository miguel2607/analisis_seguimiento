package ejerciciorefactorisado.notificaciones;

import java.util.logging.Level;
import java.util.logging.Logger;

public class ConsolaNotificadorCorreo implements NotificadorCorreo {

    // Logger propio de Java (sin librerías externas)
    private static final Logger logger = Logger.getLogger(ConsolaNotificadorCorreo.class.getName());

    @Override
    public void enviarConfirmacion(String correo, String detallesPedido) {
        // Muestra el mensaje con nivel INFO (seguro y permitido por SonarQube)
        logger.log(Level.INFO, "Enviando confirmación a {0} con detalles: {1}", new Object[]{correo, detallesPedido});
    }
}
