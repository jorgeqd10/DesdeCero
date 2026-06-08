import java.util.*;

public class ConvertStringtoPhoneFormat {
    public static void main(String args[]){
        String val = "1";
        String res = result(val);
    }
    public static String result(String s){
        char[] numbers = s.toCharArray();
        String res = "";
        int digits = s.length();
        if(digits > 0){
            if(digits < 3){
                String temp = s.substring(0,digits);
                res += "(" + temp;
            } else if(digits < 6){
                String temp = s.substring(0,3);
                res += "(" + temp + ")-";
                temp = s.substring(3,digits);
                res += "(" + temp;
            } else if(digits < 10){
                String temp = s.substring(0,3);
                res += "(" + temp + ")-";
                temp = s.substring(3,6);
                res += "(" + temp + ")-";
                temp = s.substring(6,digits);
                res += "(" + temp;
            } else if(digits == 10) {
                String temp = s.substring(0, 3);
                res += "(" + temp + ")-";
                temp = s.substring(3, 6);
                res += "(" + temp + ")-";
                temp = s.substring(6, 10);
                res += "(" + temp + ")";
            }
        } else {
            System.out.println("no data to evaluate");
        }
        System.out.println(res);
        return s;
    }
}
