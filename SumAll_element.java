//print all element of the array
public class SumAll_element {
    public static void main(String[] args) {
        int[]arr={1,3,4,6};
        int sum=0;
        for (int i = 0; i < arr.length; i++) {
            sum+=arr[i];  
        }
        System.out.println(sum);
    }
}
