package model;

import discount.Desconto;
import discount.SemDesconto;

public class Pedido{
    private String nome;
    private double valor;
    private Desconto desconto;
    private double valorDesconto;
    private String email;

    public Pedido(String nome, double valor, Desconto desconto, String email) {
        this.nome = nome;
        this.valor = valor;

        if (desconto == null) {
            this.desconto = new SemDesconto();        
        } else {
            this.desconto = desconto;
        }

        this.email = email;
    }

    public String getNome() {
        return this.nome;
    }

    public double getValor() {
        return this.valor;
    }

    public String getEmail() {
        return this.email;
    }

    public double calcularDesconto() {
        double valorDesconto = desconto.calcular(valor);
        if (valorDesconto < 0 || valorDesconto > valor){
            throw new IllegalStateException(
    "Desconto inválido: " + valorDesconto + ". Deve estar entre 0 e o valor do pedido (" + valor + ")."
);
        } 
        return valorDesconto;
    }

    public double calcularValorFinal() {
        return valor - calcularDesconto();
    }
}

