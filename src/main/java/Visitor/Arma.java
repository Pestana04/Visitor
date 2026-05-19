package Visitor;

public class Arma implements Item {

    private String nome;
    private int dano;
    private String raridade;

    public Arma(String nome, int dano, String raridade) {
        this.nome = nome;
        this.dano = dano;
        this.raridade = raridade;
    }

    public String getNome() {
        return nome;
    }

    public int getDano() {
        return dano;
    }

    public String getRaridade() {
        return raridade;
    }

    public String aceitar(Visitor visitor) {
        return visitor.exibirArma(this);
    }
}