package Visitor;

public class Roupa implements Item {

    private String nome;
    private String estilo;
    private int bonusCarisma;

    public Roupa(String nome, String estilo, int bonusCarisma) {
        this.nome = nome;
        this.estilo = estilo;
        this.bonusCarisma = bonusCarisma;
    }

    public String getNome() {
        return nome;
    }

    public String getEstilo() {
        return estilo;
    }

    public int getBonusCarisma() {
        return bonusCarisma;
    }

    public String aceitar(Visitor visitor) {
        return visitor.exibirRoupa(this);
    }
}