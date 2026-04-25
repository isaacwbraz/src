package br.com.rpg.modelo;
public class Guerreiro extends Personagem{

    public Guerreiro(String nome){
        super(nome, 150,30,25,30);

    }

    @Override
    public void atacar(Personagem alvo) {
        System.out.println(nome + " desfere um golpe poderoso!");
        int danoCalculado = (int) (ataque * 1.2);
        alvo.receberDano(danoCalculado);
        
        if(!alvo.estaVivo()){
            System.out.println(nome + " derrotou o oponente");
            this.ganharXp(50);;
        }
    }

    @Override
    public void usarHabilidadeEspecial(Personagem alvo) {

        if(mana >= 20) {
            System.out.println("Investida Furiosa");
            double causaDano = ataque * 2.5;
            alvo.receberDano((int) causaDano);
            System.out.println("Que os céus se partam e a terra se abra: receba o veredito final do meu aço!");
            mana = mana - 20;
        }else {
            System.out.println("Mana insuficiente!");
        }
    }

    @Override
    public String getTipo() {
        return "Guerreiro";
    }
}
