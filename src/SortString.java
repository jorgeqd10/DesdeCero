import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
Tienes un string que contiene numeros palabra = "10 5 8 3 28 4";
convertir a int y ordenarlos
 */
public class SortString {
    public static void main(String[] args) {
        String palabra = "10 5 8 3 28 4";
        System.out.println("solution: " +solution(palabra));
    }

    public static List<Integer> solution(String word){
        String[] num = word.split(" ");
        List<Integer> newN = new ArrayList<>();
        for(String text:num){
            newN.add(Integer.parseInt(text));
        }
        Collections.sort(newN);
        return newN;
    }
}
