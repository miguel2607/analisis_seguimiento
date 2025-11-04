package ejerciciorefactorisado.dominio;

import ejerciciorefactorisado.compartido.Errores;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class InventarioServicio {
    private final Map<String, Integer> productos = new HashMap<>();

    public void agregarProducto(String id, int cantidad) {
        if (id == null || id.isBlank()) throw new Errores.ArgumentoInvalido("El id es obligatorio.");
        if (cantidad <= 0) throw new Errores.ArgumentoInvalido("La cantidad debe ser > 0.");
        productos.put(id, productos.getOrDefault(id, 0) + cantidad);
    }

    public void eliminarProducto(String id) {
        if (!productos.containsKey(id)) throw new Errores.NoEncontrado("El producto no existe.");
        productos.remove(id);
    }

    public void reservarProducto(String id, int cantidad) {
        if (!productos.containsKey(id)) throw new Errores.NoEncontrado("El producto no existe.");
        int stock = productos.get(id);
        if (cantidad <= 0) throw new Errores.ArgumentoInvalido("La cantidad debe ser > 0.");
        if (stock < cantidad) throw new Errores.SinStockSuficiente(id, cantidad, stock);
        productos.put(id, stock - cantidad);
    }

    public int totalProductos() {
        return productos.values().stream().mapToInt(Integer::intValue).sum();
    }

    public Map<String, Integer> listarProductos() {
        return Collections.unmodifiableMap(productos);
    }
}
