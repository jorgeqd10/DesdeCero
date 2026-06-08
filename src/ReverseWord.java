//input = jorge quiroz
//output = egroj zoriuq

public class ReverseWord {

    public static void main(String args[]) {
        String word = "Jorge Quiroz";
        System.out.println("solution is:" + reverse(word));
    }

    public static String reverse(String s) {
        String[] words = s.split(" ");
        String aux = "";
        for(int i = 0; i < words.length;i++){
            aux = aux + " ";
            char[] rev = words[i].toCharArray();
            for(int j = rev.length-1; j >= 0; j--){
                aux = aux + rev[j];
            }
        }
        return aux;
    }
}
