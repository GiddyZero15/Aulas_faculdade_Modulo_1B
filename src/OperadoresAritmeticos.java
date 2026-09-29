public class OperadoresAritmeticos {
    public static void main(String[] args) {

        int x = 29;
        int y = 10;

        int soma = x + y;
        System.out.println("Soma: = " + soma); //soma

        int subtracao = x - y;
        System.out.println("Subtracao: = " + subtracao);  //Subtração

        int multiplicacao = x * y; //multiplicação
        System.out.println("Multiplicação = " + multiplicacao); //multiplicação

        int divisao = x / y;
        System.out.println("divisão = " + divisao); //Divisão

        int modulo = x % y; //Módulo (resto da divisão)
        System.out.println("modulo = " + modulo);

        //Operadores de Incremento e Drecremento
        int incremento = 10;
        int decremento = 10;

        incremento++; //Incremento (incrementa em 1)
        System.out.println("Valor apos incremento = " + incremento);

        decremento++; //decremento(decrementa em 1)
        System.out.println("Valor apos decremento = " + decremento);



        int exponencial = (int) Math.pow(x, 2);
System.out.println("Exponencial = " + exponencial);    }
}



