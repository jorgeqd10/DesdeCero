import java.util.ArrayList;
import java.util.List;

public class ArraysTips {

    public static void main(String args[]){
        int numeros[] = {1, 3, 7, 10};
        int min = 0;

        min = (int) Math.pow(10,3);
        System.out.println(min);


        ///convirtiendo una arreglo de char a un String
        char letras[] = {'h','o','l','a' };
        String palabra = new String(letras);
        System.out.println("el array se volvio string:" + palabra);

        ///////////////////////convertir un array de String a una lista
        String palabras[] = {"hello", "world", "here"};
        ArrayList<String> lista = new ArrayList<String>(List.of(palabras));
        for (String i:lista)
            System.out.println(i);

        //// regresando las 2 ultimas letras
        String word = "apple";
        System.out.println("The last reversed words of " + word + " are:" + returnWord(word));


        //usando el split
        String aux = "vamos amigos a ganar";
        String auxArray[] = aux.split(" ");
        for (String b:auxArray)
            System.out.println(b);
    }

    public static String returnWord(String word){
        char words[] = word.toCharArray();
        word = "";
        word = words[words.length-1] + " " + words[words.length-2];
        return word;
    }

}
