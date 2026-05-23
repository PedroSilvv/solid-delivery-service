package br.com.entrega.dominio.produto;

public class Pizza extends Produto {
    private final String tamanho;

    public Pizza(String nome, double preco, String tamanho) {
        super(nome, preco);
        this.tamanho = tamanho;
    }

    @Override
    public String getDescricao() {
        return getNome() + " - Pizza " + tamanho;
    }
}
