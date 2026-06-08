//te dan a = n y b = n, imprimir aab o bien bba pero sin repetir 3 veces la misma letra
//ejemplo a = 4 b = 2 entonces seria aabaab
public class AgregaLetras {
    public static void main(String[] args) {
        int a = 5, b = 15;
        System.out.println("Solution: "+solution(a, b));
    }

    public static String solution(int a, int b){
        String aux = "";
        while(a > 0 && b > 0){
            if(a > b){
                if(a-- > 0)
                    aux += "a";
                if(a-- > 0)
                    aux += "a";
                if(b-- > 0)
                    aux += "b";
            } else if (b > a){
                if(b-- > 0)
                    aux += "b";
                if(b-- > 0)
                    aux += "b";
                if(a-- > 0)
                    aux += "a";
            } else {
                if(a-- > 0)
                    aux += "a";
                if(b-- > 0)
                    aux += "b";
            }
        }



        return aux;
    }
}
