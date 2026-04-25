package br.com.rpg.modelo;
public abstract class Personagem {

    protected String nome;
    protected int nivel = 1;
    protected int vida;
    protected int vidaMaxima;
    protected int mana;
    protected int manaMaxima;
    protected int ataque;
    protected int defesa;
    protected int experiencia;

    public Personagem(String nome, int vida, int mana, int ataque, int defesa){
       this.nome = nome;
       this.vida = vida;
       this.mana = mana;
       this.ataque = ataque;
       this.defesa = defesa;
       this.vidaMaxima = vida;
       this.manaMaxima = mana;
    }

    public void exibirStatus(){
        System.out.println("----------------------");
        System.out.println("Vida: " + vida + " | Mana: " + mana + " | Nome: " + nome + " | Ataque: " + ataque + " | Defesa: " + defesa);
    }

    public boolean receberDano(int dano){
        int danoReal = dano - (defesa /2);
        if(danoReal < 0) danoReal = 0;
        vida = vida - danoReal;

        if(vida <= 0){
            vida = 0;
            return true;
        }
        return false;
    }

    public void curar(int quantidade){
        int cura = vida + quantidade;

        if(cura > vidaMaxima){
            vida = vidaMaxima;
        }
        System.out.println( nome + " curou" + quantidade + " de vida!");
    }

    public void ganharXp(int exp){
        experiencia += exp;
        System.out.println(nome + " ganhou " + exp + " de XP.");

        if(experiencia >= 100){
            subirNivel();
        }
    }

    public void subirNivel(){
        nivel++;
        vidaMaxima = vidaMaxima + 20;
        manaMaxima = manaMaxima + 10;
        ataque = ataque + 5;
        defesa = defesa + 3;

        vida = vidaMaxima;
        mana = manaMaxima;

        experiencia = 0;

        System.out.println("Level Up");
    }

    public boolean estaVivo(){

        return vida > 0;
    }

    public abstract void atacar(Personagem alvo);

    public abstract void usarHabilidadeEspecial(Personagem alvo);

    public abstract String getTipo();

    public String getNome() {return nome;}
}
