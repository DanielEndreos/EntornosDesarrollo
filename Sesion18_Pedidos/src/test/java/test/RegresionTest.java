package test;

import app.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RegresionTest {

    @Test
    void totalDe30euros_debeSer_41_3(){
        PedidoService service = new PedidoService(new InMemoryPedidoRepository());

        Pedido pedido = new Pedido();
        pedido.addProducto(new Producto("A",20));
        pedido.addProducto(new Producto("B",10));

        double total = service.crearYGuardarPedido(pedido);

        // 30* 1.21+5 = 41.3
        assertEquals(41.3, total, 0.0001);
    }
}
