package Instruções;

public class EstruturaSwitch {

    public static void main(String[] args) {
        int Diadasemana = 3;

        //4 Estrutura switch
        switch (Diadasemana) {
            case 1:
                System.out.println("domingo");
                break;
            case 2:
                System.out.println("segunda-feira");
                break;
            case 3:
                System.out.println("terça-feira");
                break;
            case 4:
                System.out.println("quarta-feira");
                break;
                case 5:
                    System.out.println("quinta-feira");
                    break;
                    case 6:
                    System.out.println("sexta-feira");
                    break;
                    case 7:
                        System.out.println("sabado");
            default:
                System.out.println("erro");
               break;
        }
    }
}
