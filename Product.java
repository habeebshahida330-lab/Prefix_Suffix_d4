//brute force

public class Product {
    public static void main(String[] args) {
        int[] arr={1,2,3,4};
        int n=arr.length;
        int pivot=-1;
        int[] product=new int[n];


        for(int i=0;i<n;i++){
       int AllPro=1;
      
        
        pivot=i;

        for(int j = 0; j<n; j++){
            if(i!=j){
                AllPro=AllPro*arr[j];
                
            }
        }
        product[i]=AllPro;
        
    }
    for(int i=0;i<n;i++){
        System.out.println(product[i]+"");

    }
           
          
       

    }

    
}
