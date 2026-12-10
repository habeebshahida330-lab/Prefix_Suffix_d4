public class SplitSum {
    public static void main(String[] args) {
        int[] arr={1,2,1,2,2};
        int n=arr.length;
        int totalSum=0;
        for(int i=0;i<n;i++){
            totalSum+=arr[i];
        }
        int leftSum=0;
        boolean found=false;
        for(int i=0;i<n;i++){
            leftSum+=arr[i];
            int rightSum=totalSum-leftSum;

            if(leftSum==rightSum){
                found=true;
                System.out.println("can be divide");
                System.out.println("split index:"+i);
                break;

            }
        }
        if(!found){
            System.out.println("cannot be divide");
        }
    }
    
}
