import java.util.Scanner;

public class producTArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No of element : ");
        int n = sc.nextInt();
       
        int[]arr = new int[n];
         int product = 1;
        System.out.print("Enter the number of element :");
        for(int i =0;i<n;i++){
            arr[i]=sc.nextInt();
                product*= arr[i];
        
    }
        System.out.print(product);
    }
}
