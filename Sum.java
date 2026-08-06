//print all the element of the array and take input of the element of that array
import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No of element : ");
        int n = sc.nextInt();
       
        int[]arr = new int[n];
         int sum = 0;
        System.out.print("Enter the number of element :");
        for(int i =0;i<n;i++){
            arr[i]=sc.nextInt();
                sum+= arr[i];
        
    }
        System.out.print(sum);
        

        // int[]arr  = {1,3,45,13,45};
        // int sum = 0;
        // for (int i = 0; i < arr.length; i++) {
        //     sum+=arr[i];
        // }
        //      System.out.print(sum);
    }
}
