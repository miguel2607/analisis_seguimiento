package ejerciciorefactorisado;

import ejerciciorefactorisado.aplicacion.RealizarPedidoCasoUso;
import ejerciciorefactorisado.dominio.InventarioServicio;
import ejerciciorefactorisado.dominio.PedidoServicio;
import ejerciciorefactorisado.notificaciones.ConsolaNotificadorCorreo;

import java.util.logging.Level;
import java.util.logging.Logger;

public class ProgramaPrincipal {

    // Logger estándar de Java
    private static final Logger logger = Logger.getLogger(ProgramaPrincipal.class.getName());

    public static void main(String[] args) {
        var inventario  = new InventarioServicio();
        var pedidos     = new PedidoServicio();
        var notificador = new ConsolaNotificadorCorreo();

        // Agregar productos al inventario
        inventario.agregarProducto("P-100", 10);
        inventario.agregarProducto("P-200", 5);

        // Crear caso de uso (flujo completo)
        var casoUso = new RealizarPedidoCasoUso(inventario, pedidos, notificador);
        casoUso.ejecutar("P-100", 3, "cliente@correo.com");

        // Registrar en logs el estado del inventario
        int total = inventario.totalProductos();
        logger.log(Level.INFO, "Stock total después de la venta: {0}", total);
    }
}

