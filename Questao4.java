import java.util.Scanner;
public class Questao4 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int[] numeros = new int[6];

        for (int posicao = 0; posicao < numeros.length; posicao++){
            System.out.println("Digite o " + (posicao + 1) + " número: ");
            numeros[posicao] = input.nextInt();
        }

    }
}
