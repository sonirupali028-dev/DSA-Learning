import java.util.*;

public class pairsArray {
    public static void printPairs(int nums[]) {
        for (int i = 0; i < nums.length; i++) {
            int curr = nums[i];
            for (int j = i + 1; j < nums.length; j++) {
                System.out.print("(" + curr + " ," + nums[j] + ")");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int nums[] = {2, 3, 4, 5, 6, 7};
        printPairs(nums);
    }
}