import java.util.HashSet;

//si es menor a 0 regresa 1
//si es una secuencia positiva 1,2,3 regresa el 4
//el primer numero que falte 1,3 regresa el 2
public class EncuentraNumber {
    public static void main(String[] args) {
        int a[] = {-2, -3, 1, 4, 8};
        System.out.println("missing number is: " + solution(a));
    }
    public static int solution(int[] a){
        boolean flag = false;
        int aux = 0;
        HashSet<Integer> number = new HashSet<>();
        for(int i:a)
            number.add(i);
        for(int i:number){
            if(i > 0){
                flag = true;
                break;
            }
        }
        if(flag){
            for(int i = 1; i <= number.size(); i++){
                if(!number.contains(i)){
                    aux = i;
                    break;
                }
            } if(aux == 0){
                aux = number.size() + 1;
            }
        } else {
            aux = 1;
        }
        return aux;
    }
}
