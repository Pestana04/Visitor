package Visitor;

public interface Visitor {

    String exibirArma(Arma arma);
    String exibirPocao(Pocao pocao);
    String exibirArmadura(Armadura armadura);
    String exibirEscudo(Escudo escudo);
    String exibirCajado(Cajado cajado);
    String exibirArco(Arco arco);
    String exibirRoupa(Roupa roupa);
}