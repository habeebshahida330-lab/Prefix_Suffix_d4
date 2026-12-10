import java.util.*;

public class EqualZeroOnes {
    public static void main(String[] args) {

        int[] a = {0, 1, 0, 1, 1, 0};

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, -1);

        int sum = 0;
        int max = 0;

        for (int i = 0; i < a.length; i++) {

            if (a[i] == 0) {
                sum--;
            } else {
                sum++;
            }

            if (map.containsKey(sum)) {

                int len = i - map.get(sum);
                max = Math.max(max, len);

            } else {
                map.put(sum, i);
            }
        }

        System.out.println("Longest Length: " + max);
    }
}