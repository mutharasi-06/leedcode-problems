import java.util.Stack;
public class pattern132 {
    public static void main(String[] args) {
        pattern132 obj = new pattern132();
        int[] nums = {3, 1, 4, 2};
        boolean result = obj.find132pattern(nums);
        System.out.println(result); 
    }

    public boolean find132pattern(int[] nums) {

        int n = nums.length;

        if (n < 3) {
            return false;
        }

        Stack<Integer> stack = new Stack<>();
        int second=Integer.MIN_VALUE;
        for (int i = n - 1; i >= 0; i--) {
            if (nums[i] < second) {
                return true;
            }
            while (!stack.isEmpty() && nums[i] > stack.peek()) {
                second = stack.pop();
            }
            stack.push(nums[i]);
        }

        return false;
    }
    
}
