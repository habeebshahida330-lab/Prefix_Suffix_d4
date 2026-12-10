import java.util.*;

public class ZeroSumCount {
    public static void main(String[] args) {

        int[] a = {1, -1, 2, -2, 3};

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int sum = 0;
        int count = 0;

        for (int i = 0; i < a.length; i++) {

            sum += a[i];

            if (map.containsKey(sum)) {
                count += map.get(sum);
            }

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        System.out.println("Count: " + count);
    }
}