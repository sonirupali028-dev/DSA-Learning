package Arrays;

public class functionArray {
    public static int update (int marks[]){
       for(int i=0; i<marks.length; i++){
         marks[i] = marks[i] + 1;
       }
       return 0;
    }
    public static void main(String args[]){
        int marks[] = {10,20,30,40,50};
        update(marks);
        System.out.println("The updated marks are: ");
        for(int i=0; i<marks.length; i++){
            System.out.print(marks[i] + " ");
        }
    }

        
}
