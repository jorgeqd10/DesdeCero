public class RotateArrays {
    public static void main(String args[]){
        int a[] = {0, -1, -3};
        int rotate = 5;
        for(int i: solution(a, rotate))
            System.out.println(i);
    }

    public static int[] solution(int[] a, int rot){
        int[] aux = new int[a.length];
        if(a.length > 1){
            for(int i = 0; i < rot; i++){
                for(int j = 0; j < a.length; j++){
                    if(j == a.length-1)
                        aux[0] = a[a.length-1];
                    else
                        aux[j+1] = a[j];
                }
                for(int x=0; x < aux.length; x++)
                    a[x] = aux[x];
            }
            return aux;
        } else
            return a;

}
}
