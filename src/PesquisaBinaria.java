import java.util.Scanner;

public class PesquisaBinaria {

    static int pesquisaBinaria(int[] lista, int item) {
        int baixo = 0;
        int alto = lista.length - 1;

        Scanner sc = new Scanner(System.in);

        while (baixo <= alto){
            int meio = (baixo + alto) /2;
            int chute = lista[meio];
            System.out.print("Digite um número: ");
            chute = sc.nextInt();
            if (chute == item){
                System.out.println("Seu numero é" + item);
            } if (chute < meio){
                baixo = meio - 1;
                System.out.println("O numero é maior");
            } if (chute > item){
                alto = meio - 1;
                System.out.println("O numero é menor");
            } else {
                System.out.println("Numero fora do jogo");
                baixo = meio + 1;
            }
        }
        return -1;
    }
}
