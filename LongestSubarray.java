import java.util.*;

public class LongestSubarray {
    public static void main(String[] args) {

        int[] a = {10, 5, 2, 7, 1, 9};
        int k = 15;

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int max = 0;

        map.put(0, -1);

        for (int i = 0; i < a.length; i++) {

            sum += a[i];

            if (map.containsKey(sum - k)) {
                int len = i - map.get(sum - k);
                max = Math.max(max, len);
            }

            if (!map.containsKey(sum)) {
                map.put(sum, i);
            }
        }

        System.out.println("Longest Length: " + max);
    }
}