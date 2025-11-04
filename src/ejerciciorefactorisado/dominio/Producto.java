package ejerciciorefactorisado.dominio;

import java.util.Objects;

/**
 * Entidad del dominio que representa un producto del inventario.
 * Se usa dentro de InventarioServicio y también para generar pedidos.
 */
public class Producto {

    private final String idProducto;
    private final String nombre;
    private int cantidadDisponible;

    public Producto(String idProducto, String nombre, int cantidadDisponible) {
        if (idProducto == null || idProducto.isBlank()) {
            throw new IllegalArgumentException("El ID del producto no puede estar vacío.");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío.");
        }
        if (cantidadDisponible < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        }

        this.idProducto = idProducto;
        this.nombre = nombre;
        this.cantidadDisponible = cantidadDisponible;
    }

    public String getIdProducto() {
        return idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidadDisponible() {
        return cantidadDisponible;
    }

    public void agregarStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a agregar debe ser mayor que cero.");
        }
        this.cantidadDisponible += cantidad;
    }

    public void reducirStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a reducir debe ser mayor que cero.");
        }
        if (cantidad > cantidadDisponible) {
            throw new IllegalArgumentException("No hay suficiente stock disponible para el producto " + idProducto);
        }
        this.cantidadDisponible -= cantidad;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Producto)) return false;
        Producto producto = (Producto) o;
        return idProducto.equals(producto.idProducto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idProducto);
    }

    @Override
    public String toString() {
        return nombre + " (ID: " + idProducto + ", Stock: " + cantidadDisponible + ")";
    }
}
