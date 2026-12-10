<<<<<<< HEAD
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
=======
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
>>>>>>> 5a12b69ff41a4b96a46bde00c6771f843b17143a
