package ejerciciorefactorisado.dominio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PedidoServicio {
    private final List<Pedido> pedidos = new ArrayList<>();

    public void crearPedido(Pedido pedido) { pedidos.add(pedido); }
    public List<Pedido> listarPedidos() { return Collections.unmodifiableList(pedidos); }
}
