package funcoes;

public class funcoesjava {
    //Função: Retorna um valo do tipo int
    public static int soma (int a, int b){
        return a+b; // Retorna a soma de a e b

    }
    public static int  subtracao () {
        int a = 100;
        int b = 60;

        return a - b; //Retorna a soma de a e b

    }
    //proceimento (void): não Retorna valor
    public static  void imprimirMensagem(String mensagem){
        System.out.println(mensagem);// Imprime a mensagem no console
    }

    public static void imprimirNatela() {
        System.out.println("Essa função não tem um parâmetro"); //Imprime a mensagem no console

    }
    public static void main (String[] args) {
        //Usando a função soma
        int resultado = soma(5, 7);
        System.out.println("O resultado da subtração é: " + resultado);
        System.out.println("O resultado da subtração é: " + soma(60, 40));


        //Usando a função subtração
        System.out.println("O Resultado da subtração é: " + subtracao());

        //Usando o procedimento de ImprimiMensagem
        imprimirMensagem("Olá, esta e uma mensagem de exemplo!");

        //Usando o procedimento sem parâmetro
        imprimirNatela();
    }

}
