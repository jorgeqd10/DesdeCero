import java.util.Arrays;

public class palindromo {

    public static void main(String args[]){
        String palabra = "hello world today";
        System.out.println("la palabra al reves es:" + reverseWord(palabra));
        palabra = reverseWord(palabra);
        System.out.println("la palabra al reves es:" + reverseWord(palabra));
    }
    public static String reverseWord(String word){
        String words[] = word.split(" ");
        word = "";
        for(int i = 0; i < words.length; i++){
            word = word + words[(words.length - 1)-i] + " ";
        }
        word = word.trim();
        return word;
    }

}
