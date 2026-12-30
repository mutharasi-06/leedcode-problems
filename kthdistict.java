import java.util.*;
public class kthdistict {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(kthDistinct(arr, k));
    }

    public static int kthDistinct(int[] arr, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        for(int num: arr) {
            if(map.get(num) == 1) {
                k--;
                if(k == 0) {
                    return num;
                }
            }
        }
        return -1;
    }
}
