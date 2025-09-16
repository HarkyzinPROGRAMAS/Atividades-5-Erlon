import java.util.Scanner;
public class Questao7 {
    public static void main(String[] args){

        Scanner verificador = new Scanner(System.in);
        int[] notas = new int[5];

        for (int indice  = 0; indice < notas.length; indice++){
            System.out.println("Digite algum número para a posição " + indice + ": ");
            notas[indice] = verificador.nextInt();
        }

        int soma = 0;
        for (int indice = 0; indice < notas.length; indice++){
            soma += notas[indice];
        }
        double media = (double) soma / notas.length;
        if (media >= 7){
            System.out.println("Aprovado com média: " + media);
        }
        else{
            System.out.println("Reprovado com média: " + media);
        }








    }
}
