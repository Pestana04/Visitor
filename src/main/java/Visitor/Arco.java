package Visitor;

public class Arco implements Item {

    private String nome;
    private int dano;
    private int alcance;

    public Arco(String nome, int dano, int alcance) {
        this.nome = nome;
        this.dano = dano;
        this.alcance = alcance;
    }

    public String getNome() {
        return nome;
    }

    public int getDano() {
        return dano;
    }

    public int getAlcance() {
        return alcance;
    }

    public String aceitar(Visitor visitor) {
        return visitor.exibirArco(this);
    }
}