package br.com.entrega.dominio.produto;

public class Hamburguer extends Produto {
    private final boolean temQueijo;

    public Hamburguer(String nome, double preco, boolean temQueijo) {
        super(nome, preco);
        this.temQueijo = temQueijo;
    }

    @Override
    public String getDescricao() {
        String descricaoDoQueijo = temQueijo ? "com queijo" : "sem queijo";
        return getNome() + " - Hamburguer " + descricaoDoQueijo;
    }
}
