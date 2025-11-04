package ejerciciorefactorisado.notificaciones;

public interface NotificadorCorreo {
    void enviarConfirmacion(String correo, String detallesPedido);
}
