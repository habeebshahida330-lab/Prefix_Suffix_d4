public class LeftRightSumDiff {
    public static void main(String[] args) {
        int [] arr={1,2,3,4,5};
        int n=arr.length;
        int totalSum=0;
        
        for(int i=0;i<n;i++){
            totalSum+=arr[i];
        }
        int leftSum=0;
        int rightSum=0;
        int minDiff=Integer.MAX_VALUE;
        int minIndex=-1;
        for(int i=0;i<n;i++){
            rightSum=totalSum-leftSum-arr[i];

            int diff=Math.abs(leftSum-rightSum);

            if(diff<minDiff){
                minDiff=diff;
                minIndex=i;
            }
            leftSum+=arr[i];
        }
        System.out.println("Minimum difference:"+minDiff);
        System.out.println("Minimum index: " + minIndex);
    }
}
