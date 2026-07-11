public class printSubarray {
    public static void printsubArray(int[] arr) {
        int totalSubarrays = 0;
    
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                }
                totalSubarrays++;
                System.out.println();
            }
            System.out.println();
        }

        System.out.println("Total subarrays: " + totalSubarrays);
    }

    public static void main(String[] args) {
        int[] arr = {3, 6, 9, 12, 15, 18};
        printsubArray(arr);
    }
}

