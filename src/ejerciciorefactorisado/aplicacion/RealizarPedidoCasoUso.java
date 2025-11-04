package ejerciciorefactorisado.aplicacion;


import ejerciciorefactorisado.dominio.InventarioServicio;
import ejerciciorefactorisado.dominio.Pedido;
import ejerciciorefactorisado.dominio.PedidoServicio;
import ejerciciorefactorisado.notificaciones.NotificadorCorreo;

public class RealizarPedidoCasoUso {
    private final InventarioServicio inventario;
    private final PedidoServicio pedidos;
    private final NotificadorCorreo notificador;

    public RealizarPedidoCasoUso(InventarioServicio inventario,
                                 PedidoServicio pedidos,
                                 NotificadorCorreo notificador) {
        this.inventario = inventario;
        this.pedidos = pedidos;
        this.notificador = notificador;
    }

    public void ejecutar(String idProducto, int cantidad, String correoCliente) {
        inventario.reservarProducto(idProducto, cantidad);
        pedidos.crearPedido(new Pedido(idProducto, cantidad));
        notificador.enviarConfirmacion(correoCliente,
                "Pedido confirmado de " + cantidad + " unidad(es) de " + idProducto);
    }
}
