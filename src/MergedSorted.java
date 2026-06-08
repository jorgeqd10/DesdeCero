//int[] c = mergeSorted(a, b);
// Asserts.assertArrayEquals(new int[] { 1, 2, 4, 7, 20, 21, 98, 99 }, c);
import java.util.Arrays;
public class MergedSorted {
    public static void main(String args[]){
        int[] a = { 4, 7, 20, 99 };
        int[] b = { 1, 2, 21, 98 };
        for(int i: solution(a, b))
            System.out.println(i);
        //   No funciona asserts porque este proyecto no tiene JUnit implementando
        // Asserts.assertArrayEquals(new int[] { 1, 2, 4, 7, 20, 21, 98, 99 }, c);
    }

    public static int[] solution(int[] a, int[] b){
        int x = 0;
        int[] c = new int[a.length + b.length];
        for(int i:a)
            c[x++] = i;
        for(int i:b)
            c[x++] = i;
        Arrays.sort(c);
        return c;
    }
}
