package ejerciciorefactorisado.dominio;

public class Pedido {
    private final String idProducto;
    private final int cantidad;

    public Pedido(String idProducto, int cantidad) {
        if (idProducto == null || idProducto.isBlank()) {
            throw new IllegalArgumentException("El id del producto es obligatorio.");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser > 0.");
        }
        this.idProducto = idProducto;
        this.cantidad = cantidad;
    }

    public String getIdProducto() { return idProducto; }
    public int getCantidad() { return cantidad; }
}
