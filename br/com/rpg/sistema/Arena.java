package br.com.rpg.sistema;

import java.util.ArrayList;

import br.com.rpg.modelo.Personagem;

public class Arena {

    public void batalhar(Personagem p1, Personagem p2) {
        System.out.println("\n╔═════════════════════════════════════════╗");
        System.out.printf("║ ⚔️  INÍCIO DA BATALHA: %s vs %s  ║\n", p1.getNome(), p2.getNome());
        System.out.println("╚═════════════════════════════════════════╝");

        while (p1.estaVivo() && p2.estaVivo()) {
            
            p1.atacar(p2);
            if (!p2.estaVivo()) {
                System.out.println("\n💀 " + p2.getNome() + " foi derrotado!");
                System.out.println("🏆 VENCEDOR: " + p1.getNome());
                break;
            }

            p2.atacar(p1);
            if (!p1.estaVivo()) {
                System.out.println("\n💀 " + p1.getNome() + " foi derrotado!");
                System.out.println("🏆 VENCEDOR: " + p2.getNome());
                break;
            }

            System.out.println("\n--- Status Atual ---");
            p1.exibirStatus();
            p2.exibirStatus();
            System.out.println("--------------------\n");
        }
    }

    public void torneio(ArrayList<Personagem> participantes) {
        if (participantes.size() < 2) {
            System.out.println("Participantes insuficientes para um torneio!");
            return;
        }

        System.out.println("\n🏟️  O GRANDE TORNEIO 'LEGENDS OF JAVA' COMEÇOU!");

        while (participantes.size() > 1) {
            Personagem lutador1 = participantes.get(0);
            Personagem lutador2 = participantes.get(1);

            batalhar(lutador1, lutador2);

            if (!lutador1.estaVivo()) {
                participantes.remove(lutador1);
                lutador2.curar(100);
                System.out.println("➤ " + lutador2.getNome() + " avançou para a próxima fase!");
            } else {
                participantes.remove(lutador2);
                lutador1.curar(100);
                System.out.println("➤ " + lutador1.getNome() + " avançou para a próxima fase!");
            }
        }

        System.out.println("\n👑 CAMPEÃO DO TORNEIO: " + participantes.get(0).getNome() + " 👑");
    }
}