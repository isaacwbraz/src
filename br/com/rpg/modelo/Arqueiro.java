package br.com.rpg.modelo;
public class Arqueiro extends Personagem {
 
    private int flechas;

    public Arqueiro(String nome) {
        super(nome, 100, 50, 28, 12);
        this.flechas = 30; 
    }

    @Override
    public void atacar(Personagem alvo) {
        if (flechas > 0) {
            System.out.println(nome + " dispara uma flecha certeira!");
            flechas--; 
            
            int danoCalculado = (int) (ataque * 1.3);
            alvo.receberDano(danoCalculado);

            if (!alvo.estaVivo()) {
                this.ganharXp(50);
            }
        } else {
            System.out.println(nome + " tentou atirar, mas a aljava está vazia!");
        }
    }

    @Override
    public void usarHabilidadeEspecial(Personagem alvo) {
        if (mana >= 15 && flechas >= 5) {
            System.out.println("\n🎯 " + nome + " usa: CHUVA DE FLECHAS!");
            System.out.println("\"O céu ficará escuro antes da sua queda!\"");
            
            mana -= 15;
            flechas -= 5;
            
            int danoEspecial = (int) (ataque * 2.0);
            alvo.receberDano(danoEspecial);

            if (!alvo.estaVivo()) {
                this.ganharXp(50);
            }
        } else {
            if (mana < 15) System.out.println("Mana insuficiente!");
            if (flechas < 5) System.out.println("Flechas insuficientes!");
        }
    }

    public void recarregarFlechas(int quantidade) {
        this.flechas += quantidade;
        System.out.println(nome + " recarregou " + quantidade + " flechas. Total: " + flechas);
    }

    @Override
    public String getTipo() {
        return "Arqueiro";
    }
}