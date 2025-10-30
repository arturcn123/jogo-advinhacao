import java.util.Scanner;
import java.util.Random;

public class JogoAdivinhacao {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String jogarNovamente = "s";

        while (jogarNovamente.equalsIgnoreCase("s")) {

            // O programa escolhe um número aleatório de 1 a 100
            int numeroSecreto = random.nextInt(50) + 1;
            int tentativa = 0;
            int tentativas = 0;

            System.out.println("=== JOGO DE ADIVINHAÇÃO ===");
            System.out.println("Tente adivinhar o número entre 1 e 50!");

            // Loop até o jogador acertar
            while (tentativa != numeroSecreto) {
                System.out.print("Digite seu palpite: ");
                tentativa = sc.nextInt();
                tentativas++;
                if (tentativas > 5) {
                    System.out.println("Limite de tentativas ultrapassado!");
                    System.out.println("O número correto era o " + random );
                    break;

                }
                if(tentativa < numeroSecreto) {
                    System.out.println("O número é MAIOR!");
                }else if(tentativa > numeroSecreto) {
                    System.out.println("O número é MENOR!");
                }else{
                    System.out.println("🎉 Parabéns! Você acertou em " + tentativas + " tentativas!");
                }
            }
            System.out.println("Deseja jogar novamente? digite (s ou n)");
            jogarNovamente = sc.next();
        }

        System.out.println("Obrigado por jogar!");
        sc.close();
    }
}
