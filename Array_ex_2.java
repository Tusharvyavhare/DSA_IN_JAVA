//Find the maximum & minimum number in an array of integers. 

import java.util.*;
public class Array_ex_2 {
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array: ");
        int size = sc.nextInt();
        int [] arr = new int[size];
        System.out.println("Enter the values in the array: ");
        // Taking input for the array
        for(int i=0;i<size;i++)
        {
            arr[i] = sc.nextInt();
        }
        // Finding the maximum and minimum values in the array
        int max = arr[0];
        int min = arr[0];
        for(int i=1;i<size;i++)
        {
            if(arr[i]>max)
            {
                max = arr[i];
            }
            if(arr[i]<min)
            {
                min = arr[i];
            }
        }
        System.out.println("Maximum value in the array is: " + max);
        System.out.println("Minimum value in the array is: " + min);
    }
}
