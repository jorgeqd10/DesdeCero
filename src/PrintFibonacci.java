import java.util.ArrayList;
import java.util.List;
/* para saber si un numero es primo debemos dividir desde el 2 hasta n-1 si todos los valores anteriores tienen residuo entonces
es un numero primo números primos entre 1 y 100: 2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89 y 97.
*/
public class PrintFibonacci {
    public static void main(String args[]){
        System.out.println("the sequence of the fibonacci is: ");
        fibonacci(10);
        //check if a list of integer contains only odd numbers
        List<Integer> aux = new ArrayList<Integer>();
        aux.add(15);
        aux.add(8);
        aux.add(6);
        System.out.println("Hay algun numero primo en la lista? " + checkOdd(aux));


    }

    public static boolean checkOdd(List<Integer> list){

        for(int i:list){
            if(i % 2 == 0)
                return false;
        }
        return true;
    }

    public static void fibonacci(int number){
        int a = 1;
        int b = 0;
        for (int i = 0; i < number; i++){
            System.out.println("values" + a);
            a = a + b;
            b = a - b;

        }


    }

}
