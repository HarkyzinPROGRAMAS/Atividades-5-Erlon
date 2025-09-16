import java.util.Scanner;
public class Questao2 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int[] vetor = {5,15,25,35,45};
        for (int posicao = 0; posicao < vetor.length; posicao++){
            System.out.println("Posição " + posicao + " / Número Correspondente = " + vetor[posicao]);
        }
        System.out.println("Qual posição você seleciona? = ");
        int escolha = input.nextInt();

        if (escolha >= 0 && escolha < vetor.length){
            System.out.println("Você escolheu a posição " + escolha + " de valor = " + vetor[escolha]);

        }
        else {
            System.out.println("Favor escolher apenas de 0 a 4");
        }




    }
}
