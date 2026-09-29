public class OperadoresLogicos {
    public static void main(String[] args){
        boolean a = true;
        boolean b = false;

        //Operador && (AND lógico)
        System.out.println("a && b: " + (a && b)); //false, por que b e false

        //Operador || (OR Lógico)
        System.out.println("a || b: " + (a || b)); //True, porque a é true

        //Operador !(NOT lógico)
        System.out.println("!a: " + (!a)); //false, porque a é true
        System.out.println("!b: " + (!b)); //true, porque b é false
    }
}
