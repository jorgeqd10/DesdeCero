/*
tenemos un arreglo desordenado {2,4,12,9,6}
ordenar los valores, encontrar la diferencia minima en este caso es 2.. si hubiese un 3 en el arreglo la DM seria 1
resultado seria [2,4] [4, 6]
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DiferenciaMinimaAbsoluta {
    public static void main(String[] args) {
        int[] a = {2,4,12,9,16,18,20};
        System.out.println(solution(a));
    }

    public static List<List<Integer>> solution(int[] a){
        Arrays.sort(a);
        int min = 100;
        List<List<Integer>> result = new ArrayList<>();
        for(int i=1; i < a.length; i++){
            if(a[i]- a[i-1] < min)
                min = a[i]- a[i-1];
        }
        System.out.println(min);
        for(int i=1; i < a.length; i++){
            if(a[i] - a[i-1] == min){
                List<Integer> pair = new ArrayList<>();
                pair.add(a[i-1]);
                pair.add(a[i]);
                result.add(pair);
            }
        }
    return result;
    }
}
