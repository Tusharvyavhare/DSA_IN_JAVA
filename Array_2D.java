import java.util.*;
public class Array_2D {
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
        sc.close();
        // Print the 2 D Array
        for(int i=0;i<rows;i++)
        {
            for(int j=0;j<coloumns;j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
