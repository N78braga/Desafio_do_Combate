/*
DESAFIO: Combate

Em um jogo de combate, cada jogador joga com um campeão. Cada campeão possui um nome, uma
quantidade de ataque, armadura e vida. O combate entre dois campeões é organizado em turnos, de modo
que em cada turno, os dois campeões se atacam. Você deve fazer um programa para instanciar dois
campeões, depois executar N turnos de combate, mostrando a cada turno o estado de cada campeão,
conforme exemplos. Se em um turno um dos campeões morrer (quantidade de vida igual a zero), o
combate deve terminar. Ao final do combate, mostrar na tela "FIM DO COMBATE".

A regra para um campeão A receber dano de outro campeão B é a seguinte:

1) A quantidade de vida do campeão A deve ser decrescida da quantidade de ataque do campeão B, descontada a
quantidade de armadura do campeão A. A quantidade de vida resultante não pode ser menor que zero.

2) Independente da quantidade de armadura do campeão A, pelo menos 1 de vida o campeão A deve perder.

Você deve criar uma classe para representar o campeão, conforme projeto abaixo.

O método takeDamage serve para fazer com que
o campeão receba dano advindo do ataque de
outro campeão, conforme regras acima.

O método status deve retornar o nome e a situação
de vida do campeão (inclusive com a palavra
"morreu" se a vida estiver a zero), conforme
exemplos.

*/

import java.util.Scanner;

import entities.Champion;

public class ChampionFigth {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite os dados do primeiro campeão: ");
        System.out.print("Nome: ");
        String nameFirstChampion = sc.nextLine();
        System.out.print("Vida inicial: ");
        int lifeFirstChampion = sc.nextInt();
        System.out.print("Ataque: ");
        int attackFirstChampion = sc.nextInt();
        System.out.print("Armadura: ");
        int armorFirstChampion = sc.nextInt();
        sc.nextLine();

        System.out.println("Digite os dados do segundo campeão: ");
        System.out.print("Nome: ");
        String nameSecondChampion = sc.nextLine();
        // sc.nextLine();
        System.out.print("Vida inicial: ");
        int lifeSecondChampion = sc.nextInt();
        System.out.print("Ataque: ");
        int attackSecondChampion = sc.nextInt();
        System.out.print("Armadura: ");
        int armorSecondChampion = sc.nextInt();

        Champion champion, champion2;
        champion = new Champion(nameFirstChampion, lifeFirstChampion, attackSecondChampion, armorFirstChampion);
        champion2 = new Champion(nameSecondChampion, lifeSecondChampion, attackFirstChampion, armorSecondChampion);

        System.out.print("Quantos turnos você deseja executar? ");
        int gameTurn = sc.nextInt();
        sc.close();

        for (int i = 0; i < gameTurn; i++) {

            int endOfLife = 0;
            if (champion.getLife() <= endOfLife || champion2.getLife() <= endOfLife) {
                break;
            }

            champion.takeDamage(champion);
            champion.takeDamage(champion2);

            System.out.println(champion.status());
            System.out.println(champion2.status());
        }

    }

}
