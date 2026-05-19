package Visitor;

public class Cajado implements Item {

    private String nome;
    private int poderMagico;
    private String elemento;

    public Cajado(String nome, int poderMagico, String elemento) {
        this.nome = nome;
        this.poderMagico = poderMagico;
        this.elemento = elemento;
    }

    public String getNome() {
        return nome;
    }

    public int getPoderMagico() {
        return poderMagico;
    }

    public String getElemento() {
        return elemento;
    }

    public String aceitar(Visitor visitor) {
        return visitor.exibirCajado(this);
    }
}