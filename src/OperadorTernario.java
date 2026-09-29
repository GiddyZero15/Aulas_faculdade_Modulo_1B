public class OperadorTernario {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        //Usando o operador ternário para determinar o maior valor
        int maior = (a > b) ? a : b;
        int maior2 = a + b;
        System.out.println("O maior valor entre " + a + " e " + b + " é " + maior);
        System.out.println("valor maior que: " + maior + " e " + maior2);

        int menor = (a < b) ? a : b;
        System.out.println("o valor " + menor +  " é menor que: " + maior2 + " e " + maior);
        int c = 3;
        int d = 4;

        int maior3 = (c < d) ? c : d;
        int maior4 = (d > c) ? d : c;

        System.out.println("O maior valor entre " + c + " e " + d + " e " + maior4);
        System.out.println("valor maior que: " + maior3 + " e " + maior4);

    }
}
