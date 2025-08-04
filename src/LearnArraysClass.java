import java.util.Arrays;

public class LearnArraysClass {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int[] arr2 = {1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(arr2));
        int index = Arrays.binarySearch(arr, 5);
        System.out.println(index);

        int []arr3 ={12,23,42,1,2,3,6};
        Arrays.sort(arr3);

        for(int i : arr3){
            System.out.print(i+" ");
        }
//        Arrays.fill(arr3, 0);

    }
}
