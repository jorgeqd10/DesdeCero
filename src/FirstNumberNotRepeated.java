public class FirstNumberNotRepeated {
    public static void main(String[] args) {
        int[] A = {4, 10, 5, 4, 2, 10};
        System.out.println("first number not repeated is:" + solution(A));
    }
    public static int solution(int[] nums){
        int x = -1;
        for(int i = 0; i < nums.length; i++){
            boolean flag = true;
            for(int j = 0; j < nums.length; j++){
                if(i != j){
                    if(nums[i] == nums[j]){
                        flag = false;
                        break;
                    }
                }
            }
            if(flag){
                x = nums[i];
                break;
            }
        }
        return x;
    }
}
