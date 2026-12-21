
import java.util.*;

class foursum {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array:");
        int n = sc.nextInt();

        int nums[] = new int[n];

        System.out.println("Enter the array elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        Arrays.sort(nums);

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {

                int pairSum = nums[i] + nums[j];

                map.put(pairSum,
                    map.getOrDefault(pairSum, 0) + 1);
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {

                int pairSum = nums[i] + nums[j];

                sum += pairSum * map.getOrDefault(pairSum, 0);
            }
        }

        System.out.println("Sum of all possible pair combinations: " + sum);

        sc.close();
    }
}
