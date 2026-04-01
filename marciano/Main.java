import java.util.Random;
import java.util.Scanner;

public class Main {

    static int recorde = Integer.MAX_VALUE;

    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);
        char jogarNovamente;

        System.out.println("=======================================");
        System.out.println(" JOGO DO MARCIANO");
        System.out.println("=======================================");
        System.out.println("Um marciano se escondeu em uma nave...");
        System.out.println("As naves são numeradas de 1 à 100.");
        System.out.println("Sua missão e encontra-lo antes que ele fuja!");
        System.out.println("=======================================\n");

        do {
            jogar(leia);

            System.out.print("\nDeseja jogar novamente? [s/n]: ");
            jogarNovamente = leia.next().toLowerCase().charAt(0);

        } while (jogarNovamente == 's');

        System.out.println("\nObrigado por jogar!");
        leia.close();
    }
    public static void jogar(Scanner leia) {
        Random s = new Random();
        int arvore = s.nextInt(100) + 1;

        int tentativa, cont = 0;
        int limiteTentativas = 7;

        System.out.println("\nO marciano se escondeu! Boa sorte!");

        while (cont < limiteTentativas) {
            System.out.print("Digite sua tentativa [1..100]: ");
            tentativa = leia.nextInt();

            if (tentativa < 1 || tentativa > 100) {
                System.out.println("Valor invalido! Digite entre 1 e 100.");
                continue;
            }

            cont++;
            System.out.println("Tentativa: " + cont + "/" + limiteTentativas);

            if (tentativa > arvore) {
                System.out.println("Esta em uma arvore menor!");
            } else if (tentativa < arvore) {
                System.out.println("Esta em uma arvore maior!");
            } else {
                System.out.println("Parabens! Voce encontrou o marciano!");
                System.out.println("Voce usou " + cont + " tentativas!");

                if (cont < recorde) {
                    recorde = cont;
                    System.out.println("Novo RECORD!");
                } else {
                    System.out.println("Recorde atual: " + recorde + " tentativas.");
                }
                return;
            }
        }

        System.out.println("\nVoce perdeu! O marciano fugiu...");
        System.out.println("Ele estava na arvore: " + arvore);
    }
}