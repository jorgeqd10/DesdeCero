//https://app.codility.com/programmers/lessons/4-counting_elements/max_counters/
public class MaxCounter {
    public static void main(String[] args) {
        int[] a = {3, 4, 4, 6, 1, 4, 4};
        int n = 5;
        for(int i: solution(a, n))
            System.out.println(i);
    }

    public static int[] solution(int[] a, int n){
        int[] aux = new int[n];
        int max = 0;
        for(int i = 0; i < aux.length; i++)
            aux[i] = 0;
        for(int i:a){
            if(i> n){
                for(int j=0; j < aux.length; j++)
                    aux[j] = max;
            } else {
                aux[i-1] = aux[i-1] + 1;
                if(aux[i-1] > max)
                    max = aux[i-1];
            }
        }
        return aux;
    }
}
