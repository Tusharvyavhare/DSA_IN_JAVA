public class arrayexample {
    public static void main(String[]args)
    {
        String[] cars={"scorpio","fortuner","thar","innova"};
        cars[1]="xuv700";
        System.out.println(cars[1]);
        System.out.println(cars.length);
        for(int i=0;i<=cars.length-1;i++)
        {
            System.out.println(cars[i]);

        }
        int[] num={10,20,30,40,50,60,70,80};
        int sum=0;
        for(int i=0;i < num.length;i++)
        {
            sum=sum+num[i];
        }
        System.out.println("Sum of array elements: " + sum);
        int lowest=num[0];
        for(int n:num)
        {
            if(n<lowest)
            {
                lowest=-n;
            }
        }
        System.out.println("Lowest number in the array: " + lowest);
    }
}
