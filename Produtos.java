package Stream;

import java.io.Serializable;

public class Produtos implements Serializable{
    private String nome;
    private double preco;
    private int quantidade;

    public Produtos(String nome, double preco, int quantidade){
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public String getNome(){
        return nome;
    }

    public double getPreco(){
        return preco;
    }

    public int getQuantidade(){
        return quantidade;
    }

    @Override
    public String toString(){
        return String.format("Produto: %s %nPreço: %.2f %nQuantidade: %d",nome, preco, quantidade);
    }
}
