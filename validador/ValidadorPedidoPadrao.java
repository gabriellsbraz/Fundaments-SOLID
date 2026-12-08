package validador;

import model.Pedido;

public class ValidadorPedidoPadrao implements ValidadorPedido {
    @Override 
    public void validar(Pedido pedido) {
        
        if (pedido.getNome() == null || pedido.getNome().isBlank()) {
            throw new IllegalArgumentException(
                "Nome inválido, preencha o campo para continuar."
            );
        }
        if (pedido.getEmail() == null || !pedido.getEmail().contains(("@"))) {
            throw new IllegalArgumentException(
                "Erro! Preencha o campo com um E-mail válido."
            );
        } 
    } 
}
