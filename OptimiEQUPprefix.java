<<<<<<< HEAD
public class OptimiEQUPprefix {
    public static void main(String[] args) {
        int[] arr={1,3,5,2,2};
        int n=arr.length;
        int pivot=-1;
        for(int k=1;k<n-2;k++){
        int leftSum=0;
        int rightSum=0;
        pivot=k;
        for(int i = 0; i<n; i++){
            if(i<pivot){
                leftSum=leftSum+arr[i];
            }else if(i>pivot){
                rightSum=rightSum+arr[i];
            }
           
          
        }
        if(leftSum==rightSum){
            System.out.println("index:"+pivot);
        }
    }

    }

    
=======
public class OptimiEQUPprefix {
    public static void main(String[] args) {
        int[] arr={1,3,5,2,2};
        int n=arr.length;
        int pivot=-1;
        for(int k=1;k<n-2;k++){
        int leftSum=0;
        int rightSum=0;
        pivot=k;
        for(int i = 0; i<n; i++){
            if(i<pivot){
                leftSum=leftSum+arr[i];
            }else if(i>pivot){
                rightSum=rightSum+arr[i];
            }
           
          
        }
        if(leftSum==rightSum){
            System.out.println("index:"+pivot);
        }
    }

    }

    
>>>>>>> 5a12b69ff41a4b96a46bde00c6771f843b17143a
}