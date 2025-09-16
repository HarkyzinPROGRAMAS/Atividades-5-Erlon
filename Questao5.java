public class Questao5 {
    public static void main(String[] args){
        int[] numeros = {2,5,8,10,15,18};
        int contaPar = 0;
        for (int num = 0; num < numeros.length; num++){

            if (numeros[num] % 2 == 0){
                System.out.println(numeros[num] + " é par!");
                contaPar++;
            }
        }
        System.out.println("Tem " + contaPar + " números pares!");




    }
}
