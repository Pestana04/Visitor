package Visitor;

public class ItemVisitor implements Visitor {

    public String exibir(Item item) {
        return item.aceitar(this);
    }

    @Override
    public String exibirArma(Arma arma) {
        return "Arma{" +
                "nome='" + arma.getNome() + '\'' +
                ", dano=" + arma.getDano() +
                ", raridade='" + arma.getRaridade() + '\'' +
                '}';
    }

    @Override
    public String exibirPocao(Pocao pocao) {
        return "Pocao{" +
                "nome='" + pocao.getNome() + '\'' +
                ", efeito='" + pocao.getEfeito() + '\'' +
                ", quantidade=" + pocao.getQuantidade() +
                '}';
    }

    @Override
    public String exibirArmadura(Armadura armadura) {
        return "Armadura{" +
                "nome='" + armadura.getNome() + '\'' +
                ", defesa=" + armadura.getDefesa() +
                ", material='" + armadura.getMaterial() + '\'' +
                '}';
    }

    @Override
    public String exibirEscudo(Escudo escudo) {
        return "Escudo{" +
                "nome='" + escudo.getNome() + '\'' +
                ", defesa=" + escudo.getDefesa() +
                ", peso=" + escudo.getPeso() +
                '}';
    }

    @Override
    public String exibirCajado(Cajado cajado) {
        return "Cajado{" +
                "nome='" + cajado.getNome() + '\'' +
                ", poderMagico=" + cajado.getPoderMagico() +
                ", elemento='" + cajado.getElemento() + '\'' +
                '}';
    }

    @Override
    public String exibirArco(Arco arco) {
        return "Arco{" +
                "nome='" + arco.getNome() + '\'' +
                ", dano=" + arco.getDano() +
                ", alcance=" + arco.getAlcance() +
                '}';
    }

    @Override
    public String exibirRoupa(Roupa roupa) {
        return "Roupa{" +
                "nome='" + roupa.getNome() + '\'' +
                ", estilo='" + roupa.getEstilo() + '\'' +
                ", bonusCarisma=" + roupa.getBonusCarisma() +
                '}';
    }
}