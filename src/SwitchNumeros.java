public class SwitchNumeros {
    public static void main(String args[]){
        int a = 7, b = 10;
        System.out.println(a + " " + b);
        b = a + b;
        a = b - a;
        b = b - a;
        System.out.println(a + " " + b);
    }
}
