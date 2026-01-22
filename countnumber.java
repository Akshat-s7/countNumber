import java.util.*;
public class countnumber {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("ENter the number of element");
        int n=sc.nextInt();
        int count=0;
        int arr[]=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
            
        }
        int max=arr[0];
        for (int i = 0; i < n; i++) {
               if (arr[i]>=max){
                max=arr[i];
               }      
        }
        for (int i = 0; i < n; i++) {
               if (arr[i]<max){
                count++;
               }      
        }


        System.out.println(count);
        

    }
}
