package Arrays;

public class BinarySearch {
    public static int binarySearch(int numbers[],int key){
        int start= 0;
        int end = numbers.length-1;

        while(start <= end){
            int mid = start + (end - start) / 2;
            // key found
            if(numbers[mid] == key){
                return mid;
            }
            if(numbers[mid] < key){
                start = mid + 1; // move to the right half
            } else {
                end = mid - 1; // move to the left half
            }
        }
        //key not found
        return -1;
    }
    public static void main(String[] args) {
        int numbers[] = {2,4,5,6,7,9,10,12};
        int key = 12;
        int index = binarySearch(numbers, key);
        if(index == -1){
            System.out.println("key not found");
        }else{
         System.out.println("index for Key is:"+ index);
        }
       
    }
}
