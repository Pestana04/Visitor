package Visitor;

public class Armadura implements Item {

    private String nome;
    private int defesa;
    private String material;

    public Armadura(String nome, int defesa, String material) {
        this.nome = nome;
        this.defesa = defesa;
        this.material = material;
    }

    public String getNome() {
        return nome;
    }

    public int getDefesa() {
        return defesa;
    }

    public String getMaterial() {
        return material;
    }

    public String aceitar(Visitor visitor) {
        return visitor.exibirArmadura(this);
    }
}