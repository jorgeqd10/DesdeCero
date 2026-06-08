import java.util.Stack;

public class WallStone {
    public static void main(String[] args) {
        int[] a = {8, 8, 5, 7, 9, 8, 7, 4, 8};
        System.out.println(solution(a));
    }

    public static int solution(int[] a){
        Stack<Integer> value = new Stack<>();
        int count = 0;
        for(int i: a){
            while(!value.isEmpty() && i < value.peek()){
                value.pop();
            }
            if(value.isEmpty() || i > value.peek()){
                value.push(i);
                count++;
            }
        }
        return count;
    }
}
