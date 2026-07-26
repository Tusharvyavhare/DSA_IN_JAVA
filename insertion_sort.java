public class insertion_sort {
    public static void main(String [] args)
    {
        int arr [] = {32 ,64, 12, 47, 87 , 15};
        int n = arr.length;

        for(int i=1;i<n;i++)
        {
            int key = arr[i];
            int j = i-1;
            while(j>=0 && arr[j] > key)
            {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
        System.out.println("Sorted array is: ");
        for(int i=0;i<n;i++)
        {
            System.out.print(arr[i] + " ");
        }

    }
}
