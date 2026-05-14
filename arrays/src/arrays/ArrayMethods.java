package arrays;

import java.util.Arrays;

public class ArrayMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//To string
		int[] arr = {10, 20, 30};
        System.out.println(Arrays.toString(arr));
        
        //Sort
        int[] arr1 = {5, 2, 8, 1};
        Arrays.sort(arr1);
        System.out.println(Arrays.toString(arr1));
        
        //Binary search
        int[] arr2 = {1, 3, 5, 7, 9};
        int index = Arrays.binarySearch(arr2, 5);
        System.out.println(index);
        
        //Equal array
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 3};

        System.out.println(Arrays.equals(a, b));
        
        //Fill
        int[] arr3 = new int[5];
        Arrays.fill(arr3, 7);

        System.out.println(Arrays.toString(arr3));
        
        //Copy of
        int[] arr4 = {1, 2, 3};
        int[] newArr = Arrays.copyOf(arr4, 5);

        System.out.println(Arrays.toString(newArr));
        
        //Copy of range
        int[] arr5 = {10, 20, 30, 40, 50};

        int[] newArr1 = Arrays.copyOfRange(arr5, 1, 4);
        System.out.println(Arrays.toString(newArr1));
    
        //Parlell sort
        int[] arr6 = {9, 3, 7, 1};
        Arrays.parallelSort(arr6);

        System.out.println(Arrays.toString(arr6));
	}

}
