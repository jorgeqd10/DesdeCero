import java.util.ArrayList;
import java.util.List;
/*
Si hay un numero primo en la lista regresa un true, si no hay ningun regresa un false
para saber si un numero es primo debemos dividir desde el 2 hasta n-1 si todos los valores anteriores tienen residuo entonces
es un numero primo números primos entre 1 y 100: 2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89 y 97.
*/
public class NumeroPrimo {
    public static void main(String args[]){
        List<Integer> lista= new ArrayList<Integer>(){{
            add(6);
            add(8);
            add(10);
        }};
        System.out.println("el primer numero primo es:" + solution(lista));
    }

    public static boolean solution(List<Integer> list){
        boolean flag = true;
        for(int i : list){
            flag = true;
            for(int j = 2; j < i; j++){
                if(i%j == 0){
                    flag = false;
                    break;
                }
            }
            if(flag){
                break;
            }
        }
        return flag;
    }
}
