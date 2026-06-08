//input = jorge quiroz
//output = egroj zoriuq
public class ReverseWords {
    public static void main(String[] args) {
        String word = "jorge quiroz";
        System.out.println("reverse word is: " + solution(word));
    }

    public static String solution(String word){
        String[] words = word.split(" ");
        String aux = "";
        for(int i = 0; i < words.length; i++){
            aux = aux + " ";
            char[] w = words[i].toCharArray();
            for(int j = w.length - 1; j >= 0; j--){
                aux = aux + w[j];
            }
        }
        return aux;
    }
}
