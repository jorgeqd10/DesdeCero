/*
I am giving a target(total sum) so identify what are the indexes of the elements in order to sum these values
 */
import java.util.ArrayList;
import java.util.List;

public class TwoSums {
    public static void main(String[] args) {
        int[] a = {2, 7, 11, 1, 5, 15, 4, 21, 8};
        int target = 9;
        System.out.println("indexes are: " + solution(a, target));
    }

    public static List<List<Integer>> solution(int[] a, int t){
        List<List<Integer>> result = new ArrayList<>();

        for(int i = 0; i < a.length; i++){
            boolean flag = true;
            if(flag){
                for(int j = 0; j < a.length; j++){
                    if(i != j){
                        if(a[i] + a[j] == t){
                            List<Integer> pair = new ArrayList<>();
                            pair.add(i);
                            pair.add(j);
                            result.add(pair);
                            flag = false;
                            break;
                        }
                    }
                }
            }
        }
        return result;
    }
}
