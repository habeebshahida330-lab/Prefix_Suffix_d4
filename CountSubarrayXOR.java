import java.util.*;

public class CountSubarrayXOR {
    public static void main(String[] args) {

        int[] a = {4, 2, 2, 6, 4};
        int k = 6;

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int xor = 0;
        int count = 0;

        for (int i = 0; i < a.length; i++) {

            xor = xor ^ a[i];

            int remaining = xor ^ k;

            if (map.containsKey(remaining)) {
                count += map.get(remaining);
            }

            map.put(xor, map.getOrDefault(xor, 0) + 1);
        }

        System.out.println("Count: " + count);
    }
}