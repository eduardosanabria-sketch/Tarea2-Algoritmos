//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Pila <Integer> pilaNum = new Pila();
        Pila <String> pilaChar = new Pila();
        Pila <String> pilaSim = new Pila();
        String cadena = "({}[{()}])";
        pilaChar.push("x");
        pilaChar.push("y");
        pilaChar.push("z");
        pilaChar.push("w");
        pilaChar.push("x");
        pilaChar.pop();
        int[] vector = {4,6,8,2,9,7,44,66};
        System.out.println("Metodo para ordenar numeros: ");
        System.out.println(pilaNum.ordenarVector(vector)+"");
        System.out.println("Metodo para invertir pila:");
        System.out.println(pilaChar);
        System.out.println(pilaChar.invertirPila());
        System.out.println("Metodo para revisar sintaxis de cadena:");
        System.out.println(cadena);
        System.out.println(pilaSim.revisarSintaxis(cadena)+ " ");


    }
}