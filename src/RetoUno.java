/*
We are given two strings P and Q, each consisting of N lowercase English letters. For each position in the strings,
we have to choose one letter from either P or Q, in order to construct a new string S, such that the number of distinct
letters in S is minimal. Our task is to find the number of distinct letters in the resulting string S.
For example, if P = "ca" and Q = "ab", S can be equal to: "ca", "cb", "aa" or "ab". String "aa" has only one distinct letter
('a'), so the answer is 1 (which is minimal among those strings).
 */
public class RetoUno {
    public static void main(String[] args) {
        String P = "abc", Q = "bcd";
        System.out.println("minimo de palabras es:" +solution(P, Q));
    }

    public static int solution(String a, String b){
        int min = 0;
        String aux = "", aux2 = "";
        for(int i = 0; i < a.length(); i++){
            aux = aux + a.charAt(i);
            for(int j = 0; j < b.length(); j++){
                if(i != j){
                    aux = aux + b.charAt(j);
                }
                aux2 = aux2 + aux;
                aux = "";
            }
        }
        System.out.println(aux2);

        return min;
    }
}
