import java.util.Scanner;
import java.util.Arrays;
public class Main {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int size = sc.nextInt();

        int[] nums = new int[size];

        System.out.println("Enter " + size + " elements in arrayt");
        for(int i=0;i<nums.length;i++){
            nums[i]=sc.nextInt();
        }
        System.out.println("the array si: " + Arrays.toString(nums));

        Kadane kadaneAlgo = new Kadane();
        int result=kadaneAlgo.maxSum(nums);
        System.out.println("THe result is: " + result);

        
        
    }
    
}
