public class LeftRightSum {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int n=arr.length;
        int totalSum=0;
        for(int i=0;i<n;i++){
            totalSum=totalSum+arr[i];

        }
        int leftSum=0;
        for(int i=0;i<n;i++){
            int rightSum=totalSum+leftSum-arr[i];
            System.out.println("\nElements:"+arr[i]);
            System.out.println("leftSum:"+leftSum);
            System.out.println("rightSum"+rightSum);
         
            leftSum=leftSum+arr[i];

        }
        

    }
}
