public class MaxSuffixSum {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int n=arr.length;
        int [] suffixSum=new int[n];
        suffixSum[n-1]=arr[n-1];
        for(int i=n-2;i>=0;i--){
            suffixSum[i]=suffixSum[i+1]+arr[i];
        }
        for(int i=0;i<n;i++){
            System.out.println(suffixSum[i]+"");
        }
        int Max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(suffixSum[i]>Max){
                Max=suffixSum[i];
            }
        }
        System.out.println("Maximum Suffix Sum:"+Max);
    }
}
