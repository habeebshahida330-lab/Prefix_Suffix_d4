
public class SumLastK {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8, 10};
        int k = 3;

        int sum = 0;

        for (int i = arr.length - k; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        System.out.println("Sum = " + sum);
    }
}
