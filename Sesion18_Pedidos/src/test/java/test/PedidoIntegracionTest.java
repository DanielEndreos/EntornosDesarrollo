package test;

import app.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PedidoIntegracionTest {

    @Test
    void flujoCompleto_crearCalcularGuardar_listar(){
        PedidoRepository repo = new InMemoryPedidoRepository();
        PedidoService service = new PedidoService(repo);

        Pedido pedido = new Pedido();
        pedido.addProducto(new Producto("Teclado", 20));
        pedido.addProducto(new Producto("Ratón", 10));

        double total = service.crearYGuardarPedido(pedido);

        assertTrue(total>0);
        assertEquals(1, repo.listar().size());
        assertEquals(2, repo.listar().get(0).getProductos().size());
    }
}
