<<<<<<< HEAD
public class Normal {
    public static void main(String[] args) {
        int[] arr={1,3,5,2,2};
        int totalSum=0;
        for(int num:arr){
            totalSum= totalSum+num;
        }
        int leftSum=0;
        for(int i=0;i<arr.length;i++){
            int rightSum=totalSum-leftSum-arr[i];
            if(leftSum== rightSum){
                System.out.println(i);
                return;
            }
            leftSum=leftSum+arr[i];
        }
        System.out.println("No equilibrium index");

    }
    
}
=======
public class Normal {
    public static void main(String[] args) {
        int[] arr={1,3,5,2,2};
        int totalSum=0;
        for(int num:arr){
            totalSum= totalSum+num;
        }
        int leftSum=0;
        for(int i=0;i<arr.length;i++){
            int rightSum=totalSum-leftSum-arr[i];
            if(leftSum== rightSum){
                System.out.println(i);
                return;
            }
            leftSum=leftSum+arr[i];
        }
        System.out.println("No equilibrium index");

    }
    
}
>>>>>>> 5a12b69ff41a4b96a46bde00c6771f843b17143a
