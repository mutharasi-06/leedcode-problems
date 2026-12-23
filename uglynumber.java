
import java.util.*;

class uglynumber {

    public static void main(String args[]) {

        int n = 3;
        int a = 2;
        int b = 3;
        int c = 5;

        long low = 1;
        long high = 2000000000L;

        while (low < high) {

            long mid = low + (high - low) / 2;

            long count = mid / a + mid / b + mid / c;

            count -= mid / lcm(a, b);
            count -= mid / lcm(b, c);
            count -= mid / lcm(a, c);

            count += mid / lcm(lcm(a, b), c);

            if (count < n) {
                low = mid + 1;
            } 
            else {
                high = mid;
            }
        }

        System.out.println(low);
    }

    public static long gcd(long a, long b) {

        while (b != 0) {

            long temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    public static long lcm(long a, long b) {

        return (a / gcd(a, b)) * b;
    }
}
