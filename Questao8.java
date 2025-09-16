public class Questao8 {
    public static void main(String[] args) {
        int[] vetor = {1, 2, 3, 4, 5};

        System.out.println("Vetor original:");
        for (int indice = 0; indice < vetor.length; indice++) {
            System.out.print(vetor[indice] + " ");
        }

        for (int indice = 0; indice < vetor.length / 2; indice++) {
            int temp = vetor[indice];
            vetor[indice] = vetor[vetor.length - 1 - indice];
            vetor[vetor.length - 1 - indice] = temp;
        }

        System.out.println("\nVetor invertido:");
        for (int indice = 0; indice < vetor.length; indice++) {
            System.out.print(vetor[indice] + " ");
        }
    }
}
