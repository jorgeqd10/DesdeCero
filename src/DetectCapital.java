/*
return true if given word is USA, alllowercase and Firstuppercase
return false if is different
 */
public class DetectCapital {
    public static void main(String[] args) {
        String word = "uSa";
        System.out.println(solution(word));
    }

    public static boolean solution(String w){
        char[] pieces = w.toCharArray();
        String aux = w;
            //boolean check1 = ;
            if(Character.isUpperCase(pieces[0])){
                if(Character.isUpperCase(pieces[1]))
                    aux = aux.toUpperCase();
                 else {
                    for(int i = 2; i < pieces.length; i++){
                        if(!Character.isLowerCase(pieces[i]))
                            return false;
                    }
                }
            } else
                aux = aux.toLowerCase();
        if(aux.equals(w))
            return true;
        else
            return false;
    }
}
