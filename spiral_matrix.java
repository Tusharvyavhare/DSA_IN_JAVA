
import java.util.*;
public class spiral_matrix {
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
        // Print the 2 D Array in Spiral Order
        int top = 0, bottom = rows - 1, left = 0, right = coloumns - 1;
        while(top <= bottom && left <= right)
        {
            for(int i=left;i<=right;i++)
            {
                System.out.print(arr[top][i]+" ");
            }
            top++;
            for(int i=top;i<=bottom;i++)
            {
                System.out.print(arr[i][right]+" ");
            }
            right--;
            if(top <= bottom)
            {
                for(int i=right;i>=left;i--)
                {
                    System.out.print(arr[bottom][i]+" ");
                }
                bottom--;
            }
            if(left <= right)
            {
                for(int i=bottom;i>=top;i--)
                {
                    System.out.print(arr[i][left]+" ");
                }
                left++;
            }
        }
    }
}
