package test;

import app.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PerformanceTest {
    @Test
    void calcularTotal_deberiaSerRapido() {
        PedidoService service = new PedidoService(new InMemoryPedidoRepository());

        Pedido pedido = new Pedido();
        for (int i = 0; i < 1000; i++) {
            pedido.addProducto(new Producto("P" + i, 1));
        }

        long inicio = System.nanoTime();
        double total = service.calcularTotal(pedido);
        long fin = System.nanoTime();

        long tiempoMs = (fin - inicio) / 1_000_000;

        assertTrue(total > 0);
        assertTrue(tiempoMs < 50, "Demasiado lento: " + tiempoMs + " ms");
    }
}
