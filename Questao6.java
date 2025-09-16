import java.util.Scanner;

public class Questao6 {
    public static void main(String[] args){
        int vetor[] = {4, 8, 15, 16, 23, 42};
        Scanner verificador = new Scanner(System.in);
        System.out.println("Digite um número: ");
        int digitado = verificador.nextInt();
        boolean encontrado = false;

        for (int indice = 0; indice < vetor.length; indice++){
            if (digitado == vetor[indice]){
                encontrado = true;
                break;
            }
        }

        if (encontrado){
            System.out.println("O número está no vetor!");
        } else {
            System.out.println("O número não está no vetor.");
        }


    }
}
