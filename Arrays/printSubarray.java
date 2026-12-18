package Arrays;
import java.util.*;
public class printSubarray {
    public static int printSubarray(int nums[]){
        int totalSubarray = 0;
        for(int i = 0; i<nums.length; i++){
            for(int j = i; j <nums.length; j++){
                for(int k = i ; k <=j; k++){
                    System.out.print(nums[k] + " ");
                }
                System.out.println();
            }
        }
        return totalSubarray;
    }
    public static  void main(String[] args){
        int nums[] = {2, 3, 4, 5, 6, 7};
        printSubarray(nums);
    }
}