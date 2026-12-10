
import java.util.*;

public class ZeroSumSubarray {

    public static void main(String[] args) {

        int[] a = {4, 2, -3, 1, 6};

        HashSet<Integer> set = new HashSet<>();

        int sum = 0;
        boolean found = false;

        for (int i = 0; i < a.length; i++) {

            sum = sum + a[i];

            if (sum == 0 || set.contains(sum)) {

                found = true;
                break;
            }

            set.add(sum);
        }

        if (found) {
            System.out.println("Zero Sum Subarray Exists");
        } else {
            System.out.println("Zero Sum Subarray Not Exists");
        }
    }
}
