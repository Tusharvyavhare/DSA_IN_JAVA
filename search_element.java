// Search for an element in a 2D array
import java.util.*;
public class search_element {
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of rows: ");
        int rows = sc.nextInt();
        System.out.println("enter the number of coloumns: ");
        int coloumns = sc.nextInt();
        int [][] arr =new int[rows][coloumns];
        System.out.println("Enter the values in the array: ");
        // Taking input for the 2D array        
        for(int i=0;i<rows;i++)
        {
            for(int j=0;j<coloumns;j++)
            {
                arr[i][j] = sc.nextInt();
            }
        }       
        System.out.println("Enter the element to search: ");
        int element = sc.nextInt();
        boolean found = false;
        // Searching for the element in the 2D array
        for(int i=0;i<rows;i++)
        {
            for(int j=0;j<coloumns;j++)
            {
                if(arr[i][j] == element)
                {
                    found = true;
                    break;
                }
            }
            if(found)
            {
                break;
            }
        }
        if(found)
        {
            System.out.println("Element " + element + " is found in the array.");
        }
        else
        {
            System.out.println("Element " + element + " is not found in the array.");
        }
    }
}
