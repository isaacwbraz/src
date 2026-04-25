package br.com.rpg.modelo;
public class Mago extends Personagem{


    public Mago(String nome){
        super(nome, 80,120,30,8);
    }

    @Override
    public void atacar(Personagem alvo) {
        if (mana >= 10){
            System.out.println(nome + " lança uma bola de fogo!");
            mana = mana - 10;
            double causaDano = ataque * 1.5;
            alvo.receberDano((int) causaDano);
            if(!alvo.estaVivo()){
                this.ganharXp(50);
            }else{
                System.out.println("Mana insuficiente");
            }
        }

    }

    @Override
    public void usarHabilidadeEspecial(Personagem alvo) {

        if(mana >= 40) {
            System.out.println("Meteoro Arcano");
            double causaDano = ataque * 3.0;
            alvo.receberDano((int) causaDano);
            System.out.println("Três segundos para o impacto. Aproveite o brilho, é a última coisa que verá.");
            mana = mana - 40;
            if(!alvo.estaVivo()){
                this.ganharXp(50);
            }else{
                System.out.println("Mana insuficiente");
            }
        }
    }

    public void regenerarMana(int quantidade){

        this.mana += quantidade;
        if(this.mana > manaMaxima){
            this.mana = manaMaxima;
        }
        System.out.println(nome + " meditou e recuperou " + quantidade + " de mana!");
    }

    @Override
    public String getTipo() {
        return "Mago";
    }
}
