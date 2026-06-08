import static java.lang.Integer.parseInt;

public class CountDiv {
    public static void main(String[] args) {
        int a = 0, b = 11, c = 17;
        System.out.println("number is: " + solution(a, b, c));
    }

    public static int solution(int a, int b, int c){
        int cont = 0;
        for(int i = a; i < b; i++){
            if(i%c == 0) cont++;
        }
        return cont;
    }
}
