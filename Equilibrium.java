<<<<<<< HEAD

//brute force

public class Equilibrium {
    public static void main(String[] args) {
        int[] arr={1,3,5,2,2};
        int n=arr.length;
        for(int i = 1; i<n; i++){
            int leftSum=0;
            int rightSum=0;
            for(int j=0;j<i;j++){
                leftSum=leftSum+arr[j];
            }
            for(int j=i+1;j<n;j++){
                rightSum=rightSum+arr[j];
            }
            if(leftSum==rightSum){
                System.out.println("Equlibrilium:"+i);
                return;
            }

            
        }
        System.out.println("no equlibrilium");
    }
    
}
=======

//brute force

public class Equilibrium {
    public static void main(String[] args) {
        int[] arr={1,3,5,2,2};
        int n=arr.length;
        for(int i = 1; i<n; i++){
            int leftSum=0;
            int rightSum=0;
            for(int j=0;j<i;j++){
                leftSum=leftSum+arr[j];
            }
            for(int j=i+1;j<n;j++){
                rightSum=rightSum+arr[j];
            }
            if(leftSum==rightSum){
                System.out.println("Equlibrilium:"+i);
                return;
            }

            
        }
        System.out.println("no equlibrilium");
    }
    
}
>>>>>>> 5a12b69ff41a4b96a46bde00c6771f843b17143a
