public class selection_sort {
    public static void main(String [] args)
    {
        int arr [] = {32 ,64, 12, 47, 87 , 15};
        int n = arr.length;

        for(int i=0;i<n-1;i++)
        {
            int min_index = i;
            for(int j=i+1;j<n;j++)
            {
                if(arr[j] < arr[min_index])
                {
                    min_index = j;
                }
            }
            int temp = arr[min_index];
            arr[min_index] = arr[i];
            arr[i] = temp;
        }
        System.out.println("Sorted array is: ");
        for(int i=0;i<n;i++)
        {
            System.out.print(arr[i] + " ");
        }

    }
}
