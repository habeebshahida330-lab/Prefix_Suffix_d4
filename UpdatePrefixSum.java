<<<<<<< HEAD

public class UpdatePrefixSum {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8, 10};

        // Update element
        int index = 2;
        int newValue = 15;

        arr[index] = newValue;

        // Create prefix sum array
        int[] prefix = new int[arr.length];

        prefix[0] = arr[0];

        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        // Print updated array
        System.out.println("Updated Array:");

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        // Print prefix sum array
        System.out.println("\nPrefix Sum Array:");

        for (int i = 0; i < prefix.length; i++) {
            System.out.print(prefix[i] + " ");
        }

        // Range sum query (L = 1, R = 3)
        int L = 1;
        int R = 3;

        int sum;

        if (L == 0) {
            sum = prefix[R];
        } else {
            sum = prefix[R] - prefix[L - 1];
        }

        System.out.println("\nRange Sum = " + sum);
    }
}
=======

public class UpdatePrefixSum {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8, 10};

        // Update element
        int index = 2;
        int newValue = 15;

        arr[index] = newValue;

        // Create prefix sum array
        int[] prefix = new int[arr.length];

        prefix[0] = arr[0];

        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        // Print updated array
        System.out.println("Updated Array:");

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        // Print prefix sum array
        System.out.println("\nPrefix Sum Array:");

        for (int i = 0; i < prefix.length; i++) {
            System.out.print(prefix[i] + " ");
        }

        // Range sum query (L = 1, R = 3)
        int L = 1;
        int R = 3;

        int sum;

        if (L == 0) {
            sum = prefix[R];
        } else {
            sum = prefix[R] - prefix[L - 1];
        }

        System.out.println("\nRange Sum = " + sum);
    }
}
>>>>>>> 5a12b69ff41a4b96a46bde00c6771f843b17143a
