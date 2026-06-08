public class CuentaLetras {

    public static void main(String args[]){
        String palabra = "vamos a contar las letras";
        char l = 'a';
        System.out.println("la cantidad de letras a son:" +solution(palabra, l));
    }

    public static int solution(String p, char l){
        int cont = 0;
        char[] pa = p.toCharArray();
        for(Character c:pa)
            if(c==l)
                cont++;
        return cont;
    }

}
