public class bubble_sort {
    public static void main(String [] args)
    {
        int arr [] = {32 ,64, 12, 47, 87 , 15};
        int n = arr.length;

        for(int i=0;i<n-1;i++)
        {
            for(int j=0;j<n-i-1;j++)
            {
                int temp = arr[j];
                if(arr[j] > arr[j+1])
                {
                    arr [j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        System.out.println("Sorted array is: ");
        for(int i=0;i<n;i++)
        {
            System.out.print(arr[i] + " ");
        }

    }
}
