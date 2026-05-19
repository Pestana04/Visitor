package Visitor;

public class Escudo implements Item {

    private String nome;
    private int defesa;
    private int peso;

    public Escudo(String nome, int defesa, int peso) {
        this.nome = nome;
        this.defesa = defesa;
        this.peso = peso;
    }

    public String getNome() {
        return nome;
    }

    public int getDefesa() {
        return defesa;
    }

    public int getPeso() {
        return peso;
    }

    public String aceitar(Visitor visitor) {
        return visitor.exibirEscudo(this);
    }
}