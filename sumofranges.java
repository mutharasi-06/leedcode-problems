
import java.util.*;

class sumofranges {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array:");
        int n = sc.nextInt();

        int nums[] = new int[n];

        System.out.println("Enter the array elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        long sum = 0;

        for (int i = 0; i < n; i++) {
            int small = nums[i];
            int large = nums[i];

            for (int j = i; j < n; j++) {

                if (nums[j] < small) {
                    small = nums[j];
                }

                if (nums[j] > large) {
                    large = nums[j];
                }

                sum += large - small;
            }
        }

        System.out.println("Sum of subarray ranges: " + sum);
        sc.close();
    }
}
