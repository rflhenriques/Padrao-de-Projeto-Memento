package test;

import main.Pedido;
import main.PedidoEstadoAguardandoPagamento;
import main.PedidoEstadoCancelado;
import main.PedidoEstadoPago;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    @Test
    void deveArmazenarEstados() {
        Pedido pedido = new Pedido();
        pedido.setEstado(PedidoEstadoAguardandoPagamento.getInstance());
        pedido.setEstado(PedidoEstadoPago.getInstance());
        assertEquals(2, pedido.getEstados().size());
    }

    @Test
    void deveRetornarEstadoInicial() {
        Pedido pedido = new Pedido();
        pedido.setEstado(PedidoEstadoAguardandoPagamento.getInstance());
        pedido.setEstado(PedidoEstadoPago.getInstance());
        pedido.restauraEstado(0);
        assertEquals(PedidoEstadoAguardandoPagamento.getInstance(), pedido.getEstado());
    }

    @Test
    void deveRetornarEstadoAnterior() {
        Pedido pedido = new Pedido();
        pedido.setEstado(PedidoEstadoAguardandoPagamento.getInstance());
        pedido.setEstado(PedidoEstadoCancelado.getInstance());
        pedido.setEstado(PedidoEstadoAguardandoPagamento.getInstance());
        pedido.setEstado(PedidoEstadoPago.getInstance());
        pedido.restauraEstado(2);
        assertEquals(PedidoEstadoAguardandoPagamento.getInstance(), pedido.getEstado());
    }

    @Test
    void deveRetornarExcecaoIndiceInvalido() {
        try {
            Pedido pedido = new Pedido();
            pedido.restauraEstado(0);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Índice inválido", e.getMessage());
        }
    }

}