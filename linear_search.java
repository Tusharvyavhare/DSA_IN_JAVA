public class linear_search {
    public static int linear(int [] arr, int target)
    {
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i] == target)
            {
                return i;
            }
        }
        return -1;
    }
    public static void main(String [] args)
    {
        int arr [] = {1,5,6,7,9,4,10,12,3,14,15,17,78,98,92,25};
        int target = 25;
        int result = linear(arr,target);
        if(result == -1)
        {
            System.out.println("Element not found");
        }
        else
        {
            System.out.println("Element found at index: " + result);
        }
    }
    
}
