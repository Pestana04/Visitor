package Visitor;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ItemVisitorTest {

    @Test
    void deveExibirArma() {
        Arma arma = new Arma("Espada Longa", 8, "Comum");
        ItemVisitor visitor = new ItemVisitor();

        assertEquals(
                "Arma{nome='Espada Longa', dano=8, raridade='Comum'}",
                visitor.exibir(arma)
        );
    }

    @Test
    void deveExibirPocao() {
        Pocao pocao = new Pocao("Poção de Cura", "Recupera vida", 2);
        ItemVisitor visitor = new ItemVisitor();

        assertEquals(
                "Pocao{nome='Poção de Cura', efeito='Recupera vida', quantidade=2}",
                visitor.exibir(pocao)
        );
    }

    @Test
    void deveExibirArmadura() {
        Armadura armadura = new Armadura("Cota de Malha", 16, "Aço");
        ItemVisitor visitor = new ItemVisitor();

        assertEquals(
                "Armadura{nome='Cota de Malha', defesa=16, material='Aço'}",
                visitor.exibir(armadura)
        );
    }

    @Test
    void deveExibirEscudo() {
        Escudo escudo = new Escudo("Escudo de Ferro", 2, 6);
        ItemVisitor visitor = new ItemVisitor();

        assertEquals(
                "Escudo{nome='Escudo de Ferro', defesa=2, peso=6}",
                visitor.exibir(escudo)
        );
    }

    @Test
    void deveExibirCajado() {
        Cajado cajado = new Cajado("Cajado Arcano", 12, "Fogo");
        ItemVisitor visitor = new ItemVisitor();

        assertEquals(
                "Cajado{nome='Cajado Arcano', poderMagico=12, elemento='Fogo'}",
                visitor.exibir(cajado)
        );
    }

    @Test
    void deveExibirArco() {
        Arco arco = new Arco("Arco Longo", 8, 150);
        ItemVisitor visitor = new ItemVisitor();

        assertEquals(
                "Arco{nome='Arco Longo', dano=8, alcance=150}",
                visitor.exibir(arco)
        );
    }

    @Test
    void deveExibirRoupa() {
        Roupa roupa = new Roupa("Manto Nobre", "Elegante", 2);
        ItemVisitor visitor = new ItemVisitor();

        assertEquals(
                "Roupa{nome='Manto Nobre', estilo='Elegante', bonusCarisma=2}",
                visitor.exibir(roupa)
        );
    }
}