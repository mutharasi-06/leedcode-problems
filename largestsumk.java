
import java.util.*;

class largestsumk {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the array size:");
        int n = sc.nextInt();

        int nums[] = new int[n];

        System.out.println("Enter the array elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        System.out.println("Enter the k th number:");
        int k = sc.nextInt();

        Arrays.sort(nums);

        for (int i = 0; i < n; i++) {
            if (nums[i] < 0 && k > 0) {
                nums[i] = -nums[i];
                k--;
            }
        }

        Arrays.sort(nums);

        if (k % 2 != 0) {
            nums[0] = -nums[0];
        }

        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += nums[i];
        }

        System.out.println("Largest sum: " + sum);
    }
}
