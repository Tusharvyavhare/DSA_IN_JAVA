import java.util.*;
public class Loop_in_Array {
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int [] arr = new int[size];
        // Assigning values to array
        for(int i=0;i<size;i++)
        {
            arr[i] = sc.nextInt();
        }
        System.out.println("The values in the array are: ");
        // Looping through the array to print the values
        for(int i=0;i<size;i++)
        {
            System.out.println(arr[i]);
        }
        
    }
}
