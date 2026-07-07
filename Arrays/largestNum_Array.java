package Arrays;
// import java.util.*;
public class largestNum_Array {
    public static int largestNum(int arr[]){
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        for (int i=0; i<arr.length; i++){
            if(largest < arr[i]){
                largest = arr[i];
            }
            if(smallest > arr[i]){
                smallest = arr[i];
            }
        }
        return largest;
    }
    public static int smallestNum(int arr[]){
        int smallest = Integer.MAX_VALUE;
        for (int i=0; i<arr.length; i++){
            if(smallest > arr[i]){
                smallest = arr[i];
            }
        }
        return smallest;
    }
    public static void main (String args[]){
        int arr[] = {10,20,30,40,50};
        System.out.println("The largest number in the array is: " + largestNum(arr));
        System.out.println("The smallest number in the array is: " + smallestNum(arr));
    }
}
