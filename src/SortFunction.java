public class SortFunction {

    public static void main(String args[]){
        int a[] = {5,2,9,4,6};
        int b[] = new int[a.length];
        b = solution(a);
        for (int i = 0; i < b.length; i++)
            System.out.println(b[i]);
    }

    public static int[] solution(int[] list){
        int aux = 0;
        for (int i = 0; i < list.length; i++){
            for (int j = 0; j < list.length; j++){
                if(i!=j){
                    if(list[i] < list[j]){
                        aux = list[j];
                        list[j] = list[i];
                        list[i] = aux;
                    }
                }
            }
        }
        return list;
    }
}
