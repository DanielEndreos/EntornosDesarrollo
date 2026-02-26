package test;

import app.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SeguridadBasicaTest {

    @Test
    void noPermitePedidoVacio() {
        PedidoService service = new PedidoService(new InMemoryPedidoRepository());
        Pedido pedido = new Pedido();

        assertThrows(IllegalArgumentException.class, () ->
                service.crearYGuardarPedido(pedido)
        );
    }

    @Test
    void noPermiteProductoConNombreEnBlanco() {
        assertThrows(IllegalArgumentException.class, () ->
                new Producto(" ", 10)
        );
    }
}