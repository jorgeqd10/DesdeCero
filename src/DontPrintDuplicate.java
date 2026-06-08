/*
input = karate
output = krte
 */
public class DontPrintDuplicate {
    public static void main(String args[]){
        String word = "karate";
        System.out.println("output: " + solution(word));
    }

    public static String solution(String w){
        char[] words = w.toCharArray();
        String aux = "";
        boolean flag = true;
        for (int i = 0; i < words.length; i++){
            flag = true;
            for(int j = 0; j < words.length; j++){
                if(i!=j){
                    if(words[i] == words[j]){
                        flag = false;
                    }
                }
            }
            if(flag)
                aux += words[i];
        }
        return aux;
    }

}
