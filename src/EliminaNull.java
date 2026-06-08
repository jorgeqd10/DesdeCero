/*
Tenemos una tabla que si existe la palabra NULL no la regrese su record en el print
es valido la palabra null pero no NULL
 */
public class EliminaNull {
    public static void main(String args[]){
        String a = "id,name,age,score\n1,Jack,NULL,12\n17,Betty,28,11";
        String S = "header,header\nANNUL,ANNULLED\nnull,NILL\nNULL,NULL";
        String b = "country,population,area\nUK,76m,24km";
        System.out.println(solution(a));
        System.out.println(solution(S));
        System.out.println(solution(b));
    }

    static String solution(String a){
        String rows[] = a.split("\n");
        String response = "";
        boolean flag = true;
        for (int i = 0; i < rows.length; i++){
            flag = true;
            String cell[] = rows[i].split(",");
            for (String data:cell){
                if(data.equals("NULL")){
                    flag = false;
                    break;
                }
            }
            if(flag)
                response += "\n" + rows[i];
        }
        return response;
    }
}
