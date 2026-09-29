import java.util.Arrays;

public class Vetores {
    public static void main(String[] args) {
        // --- Forma 1: inicialização com valores (literal) ---
        int[] numeros = {1, 2, 3, 4, 5};
        String[] nomes = {"Alice", "Bob", "Charlie"};

        // --- Forma 2: inicialização manual (alocando e atribuindo) ---
        int[] numerosManuais = new int[5];
        numerosManuais[0] = 10;
        numerosManuais[1] = 20;
        numerosManuais[2] = 30;
        numerosManuais[3] = 40;
        numerosManuais[4] = 50;

        String[] nomesManuais = new String[3];
        nomesManuais[0] = "Ana";
        nomesManuais[1] = "Bruno";
        nomesManuais[2] = "Caio";

        // --- Impressão correta dos arrays (usando Arrays.toString) ---
        System.out.println("Vetor 'numeros' (literal): " + Arrays.toString(numeros));
        System.out.println("Vetor 'nomes' (literal):   " + Arrays.toString(nomes));
        System.out.println("Vetor 'numerosManuais':    " + Arrays.toString(numerosManuais));
        System.out.println("Vetor 'nomesManuais':      " + Arrays.toString(nomesManuais));

        // --- Percorrendo com for: índices e valores ---
        System.out.println("\nValores do vetor 'numeros' usando FOR:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Elemento no índice [" + i + "] (posição " + (i + 1) + "): " + numeros[i]);
        }

        // --- Exemplo com for-each ---
        System.out.println("\nValores do vetor 'nomes' usando for-each:");
        for (String nome : nomes) {
            System.out.println(nome);
        }
    }
}