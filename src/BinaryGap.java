/* 9 = 1001 res = 2
529 = 1000010001 res = 4
20 = 10100 res = 1
32 = 100000 res = 0
 */
public class BinaryGap {
    public static void main(String[] args) {
        int num = 32; // 10000010001
        System.out.println("zeros gap is: " + solution(num));
    }

    public static int solution(int n){
        String num = Integer.toBinaryString(n);
        int max = 0;
        int cont = 0;
        for(int i = 0; i < num.length(); i++){
            if(num.charAt(i) == '1'){
                if(cont > max){
                    max = cont;
                    cont = 0;
                }
            } else {
                cont++;
            }
        }
    return max;
    }
}
