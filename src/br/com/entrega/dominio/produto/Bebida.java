package br.com.entrega.dominio.produto;

public class Bebida extends Produto {
    private final int volumeEmMl;

    public Bebida(String nome, double preco, int volumeEmMl) {
        super(nome, preco);
        this.volumeEmMl = volumeEmMl;
    }

    @Override
    public String getDescricao() {
        return getNome() + " - Bebida " + volumeEmMl + "ml";
    }
}
