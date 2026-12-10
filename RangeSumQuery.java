<<<<<<< HEAD

public class RangeSumQuery {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8, 10};

        int n = arr.length;

        int[] prefix = new int[n];

        // Calculate prefix sum
        prefix[0] = arr[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        // Multiple queries//L,R
        int[][] queries = {
            {1, 3},
            {0, 2},
            {2, 4}
        };

        for (int i = 0; i < queries.length; i++) {

            int L = queries[i][0];
            int R = queries[i][1];

            int sum;

            if (L == 0) {
                sum = prefix[R];
            } else {
                sum = prefix[R] - prefix[L - 1];
            }

            System.out.println(sum);
        }
    }
}
=======

public class RangeSumQuery {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8, 10};

        int n = arr.length;

        int[] prefix = new int[n];

        // Calculate prefix sum
        prefix[0] = arr[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        // Multiple queries//L,R
        int[][] queries = {
            {1, 3},
            {0, 2},
            {2, 4}
        };

        for (int i = 0; i < queries.length; i++) {

            int L = queries[i][0];
            int R = queries[i][1];

            int sum;

            if (L == 0) {
                sum = prefix[R];
            } else {
                sum = prefix[R] - prefix[L - 1];
            }

            System.out.println(sum);
        }
    }
}
>>>>>>> 5a12b69ff41a4b96a46bde00c6771f843b17143a
