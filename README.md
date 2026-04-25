# 🎮 Legends of Java - RPG System

## 📋 Sobre o Projeto
Este é um sistema de RPG desenvolvido em **Java** para consolidar os pilares da **Programação Orientada a Objetos (POO)**. O jogo simula combates entre diferentes classes de heróis, com gerenciamento de atributos, níveis, habilidades especiais e um sistema de torneio eliminatório.

## 🛠️ Conceitos de POO Aplicados
* **Classes Abstratas:** Utilizadas na base `Personagem` para definir o molde dos heróis.
* **Herança:** As classes `Guerreiro`, `Mago` e `Arqueiro` herdam comportamentos da classe pai.
* **Polimorfismo:** A `Arena` processa combates tratando qualquer herói apenas como `Personagem`, executando métodos específicos em tempo de execução.
* **Encapsulamento:** Uso de modificadores `protected` e `private` para proteger os dados sensíveis (vida, mana, flechas).
* **Sobrescrita (@Override):** Implementação única para os métodos de ataque e habilidades de cada classe.

## 📂 Estrutura de Pacotes
O projeto está organizado da seguinte forma:
* `br.com.rpg.modelo`: Contém a classe abstrata `Personagem` e as especializações (`Guerreiro`, `Mago`, `Arqueiro`).
* `br.com.rpg.sistema`: Contém a lógica da `Arena` e do sistema de batalha/torneio.
* `br.com.rpg.principal`: Contém a classe `JogoRPG` com o método `main`.

## 🚀 Como Executar

1. **Pré-requisitos:**
   * Ter o Java JDK (versão 11 ou superior) instalado.
   * Uma IDE de sua preferência (VS Code, IntelliJ ou Eclipse).

2. **Passos para execução:**
   * Clone ou baixe os arquivos do projeto.
   * Certifique-se de que a estrutura de pastas respeita os pacotes (`br/com/rpg/...`).
   * Abra o projeto na sua IDE.
   * Navegue até o arquivo `src/br/com/rpg/principal/JogoRPG.java`.
   * Execute o método `main`.

## ⚔️ Funcionalidades Implementadas
- [x] Atributos dinâmicos (Vida, Mana, Ataque, Defesa).
- [x] Sistema de Experiência e Level Up (Atributos aumentam automaticamente).
- [x] Habilidades Especiais com frases de efeito personalizadas.
- [x] Gerenciamento de recursos (Mana para Magos, Flechas para Arqueiros).
- [x] Arena de combate com turnos automatizados.
- [x] Torneio Eliminatório para múltiplos personagens.

---
**Desenvolvido por:** Isaac William Braz