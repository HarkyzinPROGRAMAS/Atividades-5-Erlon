import java.util.Scanner;

public class Questao9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] vetor = new int[5];


        for (int indice = 0; indice < vetor.length; indice++) {
            System.out.print("Digite o número para a posição " + indice + ": ");
            vetor[indice] = sc.nextInt();
        }

        System.out.print("Digite o número para multiplicar todos os elementos: ");
        int escalar = sc.nextInt();


        for (int indice = 0; indice < vetor.length; indice++) {
            vetor[indice] = vetor[indice] * escalar;
        }

       
        System.out.println("Vetor resultante:");
        for (int indice = 0; indice < vetor.length; indice++) {
            System.out.print(vetor[indice] + " ");
        }

        sc.close();
    }
}
