package Visitor;

public class Pocao implements Item {

    private String nome;
    private String efeito;
    private int quantidade;

    public Pocao(String nome, String efeito, int quantidade) {
        this.nome = nome;
        this.efeito = efeito;
        this.quantidade = quantidade;
    }

    public String getNome() {
        return nome;
    }

    public String getEfeito() {
        return efeito;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public String aceitar(Visitor visitor) {
        return visitor.exibirPocao(this);
    }
}