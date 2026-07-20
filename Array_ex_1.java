//Take an array of names as input from the user and print them on the screen.

import java.util.*;
public class Array_ex_1 {
    public static void main(String []args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array: ");
        int size = sc.nextInt();
        String [] names = new String[size];
        System.out.println("Enter the names: ");
        // Taking input for the array
        for(int i=0;i<size;i++)
        {
            names[i] = sc.next();
        }
        System.out.println("The names in the array are:");
        // Printing the names from array
        for(int i=0;i<size;i++)
        {
            System.out.println(names[i]);
        }
    }
}
