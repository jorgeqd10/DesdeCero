/*
input = aaxbb
output = x
input = aabbcc
output = _
 */

public class FirstNotRepeated {

    public static void main(String args[]){
        String s = "aabbxddee";
        System.out.println("letter not repeated is:" + firstNotRepeatingCharacter(s));
    }
    public static char firstNotRepeatingCharacter(String s){
        char letter = '_';
        char list[] = s.toCharArray();

        for(int i = 0; i < list.length; i++){
            boolean flag = true;
            for (int j = 0; j < list.length; j++){
                if(i!=j){
                    if(list[i] == list[j]){
                        flag = false;
                        break;
                    }
                }
            }
            if(flag){
                letter = list[i];
                break;
            }
        }
        return letter;
    }
}
