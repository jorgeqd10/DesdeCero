import java.util.ArrayList;
import java.util.List;

public class MinPerimeterRentangle {
    public static void main(String[] args) {
        int area = 101;
        System.out.println(solution(area));
    }

    public static int solution(int a){
        int per = a+1, aux = 0;
        List<List<Integer>> res = new ArrayList<>();
        for(int i = 1; i <= a; i++){
            for (int j = 1; j <= a; j++){
                if(i*j == a){
                    aux = (i + j);
                    aux = 2 * aux;
                    if(aux < per)
                        per = aux;

                    List<Integer> pair = new ArrayList<>();
                    pair.add(i);
                    pair.add(j);
                    res.add(pair);
                }

            }
        }
        System.out.println(res);
        return per;
    }
}
