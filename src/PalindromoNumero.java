/*
Imprimir si el numero es palindromo o no, si no es palindromo entonces sumar el numero mas su numero a la inversa
la nueva suma validar si es palindromo, hasta 10 veces se podra repetir #187 no es palindromo
 */
public class PalindromoNumero {
    public static void main(String args[]){
        int num = 185, tot = 0;
        for (int i = 1; i <= 10; i++){
            tot = num + reverseNumber(num);
            System.out.println("Iteracion #" + i + " suma de " + num + " + " + reverseNumber(num) + " es igual a:" + tot);
            if(tot == reverseNumber(tot)){
                System.out.println("son palindromos");
                break;
            } else {
                System.out.println("no son palindromos");
                num = tot;
            }
        }
    }
    public static int reverseNumber(int number){
        int reverse = 0;
        while(number != 0)
        {
            int remainder = number % 10;
            reverse = reverse * 10 + remainder;
            number = number/10;
        }
        return  reverse;
    }
}
