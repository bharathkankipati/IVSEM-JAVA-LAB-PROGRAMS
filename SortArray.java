import java.util.*;

class SortArray {
    public static void main(String args[]) {
        int arr[] = {1, 5, 3, 9, 7, 4, 2};

        System.out.println("Original Array: " + Arrays.toString(arr));

        Arrays.sort(arr);  
        System.out.println("Ascending Order of an Array: " + Arrays.toString(arr)); 
    }
}