public class TESTE {
    public static void main(String[] args) {

        System.out.println("Aqui vai uma serie de conhecimentos de teste");

        int[][] matriz = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9},
                {10, 11, 12}
        };

        System.out.println("\nValores da matriz:");

        for (int beta = 0; beta < matriz.length; beta++) {
            System.out.println("Valores da linha = " + beta);

            for (int pro = 0; pro < matriz[beta].length; pro++) {
                System.out.print(matriz[beta][pro] + " ");
                System.out.println("coluna nº " + pro);
            }
        }
    }
}
